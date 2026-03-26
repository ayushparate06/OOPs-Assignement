import java.util.ArrayList;
import java.util.Scanner;

class Book {
    private String title;
    private String author;
    private String isbn;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    public void displayBook() {
        System.out.println("Title: " + title + ", Author: " + author + ", ISBN: " + isbn);
    }

    public String getIsbn() {
        return isbn;
    }
}

class Library {
    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void removeBook(String isbn) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getIsbn().equals(isbn)) {
                books.remove(i);
                System.out.println("Book removed successfully!");
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library!");
            return;
        }
        System.out.println("\n--- Library Books ---");
        for (Book book : books) {
            book.displayBook();
        }
    }
}

public class LibraryDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        library.addBook(new Book("Java Programming", "Gosling", "ISBN001"));
        library.addBook(new Book("Data Structures", "Mark Allen", "ISBN002"));
        library.addBook(new Book("Algorithms", "Cormen", "ISBN003"));

        library.displayBooks();

        library.removeBook("ISBN002");
        library.displayBooks();

        scanner.close();
    }
}
