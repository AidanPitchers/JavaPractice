package Aggregation;

public class Main {
    /*
    Aggregation = Represents a "has-a" relationship between objects.
                  One object contains another object as part of its structure
                  but the contained object/s can exist independently.
     */
    public static void main() {
        Book book1 = new Book("Harry Potter", 302);
        Book book2 = new Book("Lord of the rings", 500);
        Book book3 = new Book("The grinch", 12);

        Book[] books = {book1,book2, book3};
        Library library = new Library("NYC Library", 1897, books);
        library.diplayInfo();
    }
}
