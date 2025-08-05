import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
    
public class Library {
     private List<Book> booksInLibrary;
    private List<Member> registeredMembers;
    
    public Library() {
        this.booksInLibrary = new ArrayList<>();
        this.registeredMembers = new ArrayList<>();
    }

    public void addBook(Book book){
        if(findBookByISBN(book.getISBN()).isPresent()){
            System.out.println("Error : book with ISBN : "+ book.getISBN() + " is already present");
            return;
        }
        booksInLibrary.add(book);
        System.out.println("Book added succesfully " + book.getTitle());
        }
        public Optional<Book> findBookByISBN(String ISBN) {
        for (Book book : booksInLibrary) {
            if (book.getISBN().equals(ISBN)) {
                return Optional.of(book);
            }
        }
        return Optional.empty();

        
    }
    public Optional<Member> findMemberByID(int memberID) {
        for (Member member : registeredMembers) {
            if (member.getmemberID() == memberID) {
                return Optional.of(member);
            }
        }
        return Optional.empty();
    }
    public void registerMember(Member member) {
        if (findMemberByID(member.getmemberID()).isPresent()) {
            System.out.println("Error: Member with ID " + member.getmemberID() + " is already registered.");
            return;
        }
        registeredMembers.add(member);
        System.out.println("Member registered: " + member.getName());
    }
    public void listAllBooks() {
        System.out.println("\n--- All Books in Library ---");
        if (booksInLibrary.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        for (Book book : booksInLibrary) {
            book.displaybookdetails();
        }
        System.out.println("----------------------------");
    }
    public void listAllMembers() {
        System.out.println("\n--- Registered Members ---");
        if (registeredMembers.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }
        for (Member member : registeredMembers) {
            member.displayMemberDetails();
        }
        System.out.println("--------------------------");
    }
    

    public void borrowBook(String ISBN, int memberID) {
        Optional<Book> bookOpt = findBookByISBN(ISBN);
        Optional<Member> memberOpt = findMemberByID(memberID);

        if (bookOpt.isEmpty()) {
            System.out.println("Borrow failed: Book with ISBN " + ISBN + " not found.");
            return;
        }
        if (memberOpt.isEmpty()) {
            System.out.println("Borrow failed: Member with ID " + memberID + " not found.");
            return;
        }

        Book book = bookOpt.get();
        Member member = memberOpt.get();

        if (book.isBorrowed()) {
            System.out.println("Borrow failed: \"" + book.getTitle() + "\" is already borrowed.");
        } else {
            book.setBorrowed(true);
            member.addBorrowedBook(book);
            System.out.println("Success: \"" + book.getTitle() + "\" borrowed by " + member.getName() + ".");
        }
    }

    public void returnBook(String ISBN, int memberID) {
        Optional<Book> bookOpt = findBookByISBN(ISBN);
        Optional<Member> memberOpt = findMemberByID(memberID);

        if (bookOpt.isEmpty()) {
            System.out.println("Return failed: Book with ISBN " + ISBN + " not found.");
            return;
        }
        if (memberOpt.isEmpty()) {
            System.out.println("Return failed: Member with ID " + memberID + " not found.");
            return;
        }

        Book book = bookOpt.get();
        Member member = memberOpt.get();

        if (!book.isBorrowed()) {
            System.out.println("Return failed: \"" + book.getTitle() + "\" was not marked as borrowed.");
        } else if (!member.getBorrowedBooks().contains(book)) { // Use member.getBorrowedBooks().contains()
            System.out.println("Return failed: \"" + book.getTitle() + "\" was not borrowed by " + member.getName() + ".");
        }
        else {
            book.setBorrowed(false);
            member.removeBorrowedBook(book);
            System.out.println("Success: \"" + book.getTitle() + "\" returned by " + member.getName() + ".");
        }
    }

}