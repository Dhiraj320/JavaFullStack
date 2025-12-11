package COREJAVA.CodeOfTheory.Constructor;

public class Book {
    int bookId;
    String title;
    String author;
    int price;


    public Book(int bookId, String title, String author, int price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public static void main(String[] args) {
        Book b1= new Book(1,"Physics", "HC Verma", 200);
        Book b2= new Book(2,"Chemistry", "NCERT", 300);
        Book b3= new Book(3,"Maths", "DC Agarwal", 400);
        System.out.println(b2.title);

    }
}
