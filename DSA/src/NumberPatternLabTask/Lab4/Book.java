package NumberPatternLabTask.Lab4;

public class Book {
    String title;
    String author;
    String ISBN;
    int yearPublished;
    int availablecopies;

    Book(String title , String author){
        this.title = title;
        this.author = author;
    }

    Book(String title , String author, String ISBN){
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
    }

    Book(String title , String author , String ISBN , int yearPublished , int availablecopies){
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
        this.yearPublished = yearPublished;
        this.availablecopies = availablecopies;
    }

    void displayBookInfo(){
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: "+ ISBN);
        System.out.println("Year Published: " + yearPublished);
        System.out.println("Available copies: " + availablecopies);
    }

    void updateCopies(int newCopies){
        this.availablecopies += newCopies;
    }
    public static void main(String[] args) {
        Book b1 = new Book("Computer Science" , "Albert" , "unknown" , 2000, 10);
        b1.updateCopies(5);
        b1.displayBookInfo();
    }
}
