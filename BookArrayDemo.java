class Book {
    String title;
    String author;
    double price;
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    void display() {
        System.out.println("Title: " + title + ", Author: " + author + ", Price: " + price);
    }
}

public class BookArrayDemo {
    public static void main(String[] args) {
        Book[] books = {
            new Book("Book1", "Author1", 10.0),
            new Book("Book2", "Author2", 20.0)
        };
        for (Book b : books) {
            b.display();
        }
    }
}