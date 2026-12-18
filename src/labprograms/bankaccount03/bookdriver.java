package labprograms.bankaccount03;

class book {
    int bookId;
    String bookName;
    String author;
    double price;

    book(){
        bookId = 101;
        bookName = "unknown";
        author = "unknown";
        price = 0.0;
    }

    book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "not assigned";
        this.price = 0.0;
    }

    book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }

    void display() {
        System.out.println("bookID:" + bookId);
        System.out.println("bookName:" + bookName);
        System.out.println("author:" + author);
        System.out.println("price:" + price);
        System.out.println("____________________________");
    }
}

public class bookdriver {
    public static void main(String[] args) {
        book b1 = new book();
        book b2 = new book(102, "java programming", "james Gosling", 650.50);
        book b3 = new book(103, "Python Programming");
        book b4 = new book(104, "Effective Java", "joshua Bloch");
        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}
