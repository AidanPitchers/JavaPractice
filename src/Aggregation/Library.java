package Aggregation;

public class Library {
    String name;
    int year;
    Book[] books;
    Library(String name, int year, Book[] books){
        this.name = name;
        this.year = year;
        this.books = books;
    }
    void diplayInfo(){
        System.out.printf("The %s was made in %d \n",this.name,this.year );
        for (Book book: books){
            System.out.print(book.title + " ");
        }
    }
}
