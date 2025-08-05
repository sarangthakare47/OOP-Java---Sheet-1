public class Book {
    private String title;
    private String author;
    private String ISBN;
    private boolean isborrowed;

    public Book(String title, String author,String ISBN){
        this.title=title;
        this.author=author;
        this.ISBN=ISBN;
        this.isborrowed=false;
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public String getISBN(){
        return ISBN;
    }
    public boolean isBorrowed() {
        return isborrowed;
    }
    public void setBorrowed(boolean borrowed) {
        isborrowed = borrowed;
    }

    public void displaybookdetails(){
        System.out.println("Title : "+ title + ", Author : "+ author + ", ISBN : "+ ISBN +  ", Status: " + (isborrowed ? "Borrowed" : "Available"));
    }
}