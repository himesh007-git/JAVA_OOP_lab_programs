class Book {
    int bookId;
    String title;
    String author;
    double price;
    static int totalBooks = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++;
    }

    void display() {
        System.out.println("ID: " + bookId + ", Title: " + title + ", Author: " + author + ", Price: Rs." + price);
    }

    
    boolean search(int id) {
        return this.bookId == id;
    }

    
    boolean search(String title) {
        return this.title.equalsIgnoreCase(title);
    }

    
    Book getCostlierBook(Book other) {
        if (this.price > other.price) {
            return this;
        } else {
            return other;
        }
    }
}

public class BookDemo {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Java Basics", "James Gosling", 450.0);
        Book b2 = new Book(102, "Clean Code", "Robert Martin", 600.0);

        System.out.println("--- Book Details ---");
        b1.display();
        b2.display();
        System.out.println("Total books created: " + Book.totalBooks);

    
        System.out.println("\nSearching for ID 101 in Book 1: " + (b1.search(101) ? "Found" : "Not Found"));
        System.out.println("Searching for 'Clean Code' in Book 2: " + (b2.search("Clean Code") ? "Found" : "Not Found"));

        Book costlier = b1.getCostlierBook(b2);
        System.out.println("\nCostlier Book:");
        costlier.display();
    }
}
