public class LibraryApp {
    public static void main(String[] args){
        Library myLibrary = new Library();

        System.out.println(" Adding Some Books ");
        Book book1 = new Book("The Renaissance State", "Girish Kuber", "2025-08051");
        Book book2 = new Book("Sapiens", "Yuval N Harari","2025-08052");
        Book book3 = new Book("Shriman-Yogi", "Ranjit Desai", "2025-08053");
        Book book4 = new Book("Harry Potter", "J K Rowling ", "2025-08054");
        Book book5 = new Book("The Great Gatsby", "F. Scott Fitzgerald", "2025-08055");

        myLibrary.addBook(book1);
        myLibrary.addBook(book2);
        myLibrary.addBook(book3);
        myLibrary.addBook(book4);
        myLibrary.addBook(book5);

        myLibrary.listAllBooks();

        System.out.println("Registering Members");
        Member member1 = new Member("Sarang Thakare", 717-1);
        Member member2 = new Member("Prathamesh Nawali", 717-2);
        Member member3 = new Member("Atahrv Pagrut", 717-3);
        Member member4 = new Member("Parth Bendre", 717-4);

        myLibrary.registerMember(member1);
        myLibrary.registerMember(member2);
        myLibrary.registerMember(member3);
        myLibrary.registerMember(member4);

        myLibrary.listAllMembers();

        System.out.println("\n Borrowing Books");
        myLibrary.borrowBook("2025-08051", 717-1);
        myLibrary.borrowBook("2025-08052", 717-2);
        myLibrary.borrowBook("2025-08053", 717-3);

        myLibrary.listAllBooks(); 
        member1.viewborrowedbooks();
        member2.viewborrowedbooks();


    }
}