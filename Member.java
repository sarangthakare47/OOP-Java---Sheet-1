import java.util.ArrayList;
import java.util.List;

public class Member {
    private String name;
    private int memberID;
    private List<Book> borrowedbooks;

    public Member(String name, int memberID){
        this.name = name;
        this.memberID = memberID;
        this.borrowedbooks = new ArrayList<>();
    }

    public String getName(){
        return name;
    }
    public int getmemberID(){
        return memberID;
    }
    public List<Book> getBorrowdBooks(){
        return new ArrayList<>(borrowedbooks);
    }

    public void addBorrowedBook(Book book){
        if(!borrowedbooks.contains(book)){
            borrowedbooks.add(book);
        }
    }

    public void removeBook(Book book){
        borrowedbooks.remove(book);
    }
    public void viewborrowedbooks(){
        System.out.println(name + "'s borrowed books");
        if(borrowedbooks.isEmpty()){
            System.out.println("No book currently borrowed");
        }
        else{
            for(Book book : borrowedbooks){
                System.out.println("-" + book.getTitle()+ " by "+ book.getAuthor());
            }
        }
    }
    public void displayMemberInfo(){
        System.out.println("Member name : " + name + "Member ID : " + memberID);
        viewborrowedbooks();
    }
    public void displayMemberDetails() {
        System.out.println("Member Name: " + name + ", Member ID: " + memberID);
        viewborrowedbooks(); // Also display borrowed books when details are shown
    }
    public void removeBorrowedBook(Book book) {
        borrowedbooks.remove(book);
    }
    public List<Book> getBorrowedBooks() {
        return new ArrayList<>(borrowedbooks);
    }

        @Override
        public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Member member = (Member) obj;
        return memberID == member.memberID;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(memberID);
    }
}