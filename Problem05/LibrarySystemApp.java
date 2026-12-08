class Book {
    private String title;
    private String author;

    // Constructor 1: sets only title (author remains null)
    public Book(String title) {
        this.title = title;
    }

    // Constructor 2: sets both title and author
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public String getTitle() {
        return this.title;
    }

    public String getAuthor() {
        return this.author;
    }

    public void displayInfo() {
        System.out.println("Title: " + this.title +
                ", Author: " + (this.author != null ? this.author : "Not specified"));
    }
}

public class LibrarySystemApp {

    public static void main(String[] args) {
        Book book1 = new Book("Clean Code");
        Book book2 = new Book("Effective Java", "Joshua Bloch");

        book1.displayInfo();
        book2.displayInfo();
    }
}