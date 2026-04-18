package OOPS;


import java.util.ArrayList;
import java.util.Scanner;

interface FineCalculator{
    public double calculateFine(int daysLate);
}

class Book{
    private int bookID;
    private String title;
    private String author;
    private boolean isAvailable;

    Book(int bookID , String title , String author, boolean isAvailable){
        this.author = author;
        this.isAvailable = isAvailable;
        this.title = title;
        this.bookID = bookID;
    }

    public void displayBook(){
        System.out.println("Book ID: " + this.bookID + "\nTitle: " + this.title + "\nAuthor: " + this.author + "\nisAvailable: " + this.isAvailable);
    }


    public void borrowBook(){
        if(this.isAvailable == true){
            this.isAvailable = false;
            System.out.println("Book borrow successfully.");
        }else {
            System.out.println("Book is not-available.");
        }
    }
    public void returnBook(){
        if(this.isAvailable == false){
            this.isAvailable = true;
            System.out.println("Book return successfully.");
        }else{
            System.out.println("Book already available.");
        }
    }

    public int getBookId(){return this.bookID;}
    public String getTitle(){return this.title;}
    public boolean getisAvailable(){return this.isAvailable;}

}

class AcademicBook extends Book{
    private String subject;
    private int edition;

    AcademicBook(int bookID , String title , String author, boolean isAvailable, String subject , int edition){
        super(bookID, title, author, isAvailable);
        this.subject = subject;
        this.edition = edition;
    }


    @Override
    public void displayBook(){
        super.displayBook();
        System.out.println("Subject: " + this.subject + "\nEdition: " + this.edition);
    }
}

class StoryBook extends Book{
    private String genre;

    StoryBook(int bookID , String title , String author, boolean isAvailable, String  genre){
        super(bookID, title, author, isAvailable);
        this.genre = genre;
    }


    @Override
    public void displayBook(){
        super.displayBook();
        System.out.println("Genre: " + this.genre);
    }
}
class User{
    private int userId;
    private String name;
    private int borrowBooksCount;

    User(int userId , String name , int borrowBooksCount){
        this.userId = userId;
        this.name = name;
        this.borrowBooksCount = borrowBooksCount;
    }
    public boolean canBorrow(){return true;}

    public void borrowBook(){borrowBooksCount++;}

    public void returnBook(){ borrowBooksCount--;}

    public void displayUser(){
        System.out.println("User Id: " + this.userId + "\nName: " + this.name + "\nBorrow Books: " + this.borrowBooksCount);
    }

    public int getBorrowBooksCount(){return this.borrowBooksCount;}
}

class Student extends User implements FineCalculator{

    @Override
    public boolean canBorrow() {
        if(getBorrowBooksCount() < 3){
            return true;
        }else {
            return false;
        }
    }

    @Override
    public void displayUser(){
        super.displayUser();
    }

    Student(int userId , String name , int borrowBooksCount){
        super(userId, name, borrowBooksCount);
    }

    public double calculateFine(int daysLate){
        double totalFine = daysLate * 10;
        return totalFine;
    }
}

class Teacher extends User implements FineCalculator{


    Teacher(int userId , String name , int borrowBooksCount){
        super(userId, name, borrowBooksCount);
    }

    @Override
    public void displayUser(){
        super.displayUser();
    }

    @Override
    public boolean canBorrow() {
        if(getBorrowBooksCount() < 5 ){
            return true;
        }else {
            return false;
        }
    }

    public double calculateFine(int daysLate){
        double totalFine = daysLate * 5;
        return totalFine;
    }
}
public class SmartLibraryManagementSystem {
    public static void addBook(ArrayList<Book> books , Scanner sc ){
        System.out.println("\n--- ADD BOOK ---");
        System.out.print("1)Academic Book\n2)Story Book\nEnter choice: ");
        int bChoice = sc.nextInt();

        switch (bChoice){
            case 1:
                System.out.print("Enter book id: ");
                int aBookId = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter title of book: ");
                String aTitle = sc.nextLine();

                System.out.print("Enter Author name: ");
                String aAuthor = sc.nextLine();

                System.out.print("Enter is Available: ");
                boolean aAvailable = sc.nextBoolean();
                sc.nextLine();

                System.out.print("Enter Subject: ");
                String aSubject = sc.nextLine();

                System.out.print("Enter the edition of book: ");
                int aEdition = sc.nextInt();

                AcademicBook academicBook = new AcademicBook(aBookId,aTitle,aAuthor,aAvailable,aSubject,aEdition);
                books.add(academicBook);
                System.out.println("Successfully added");
                break;
            case 2:
                System.out.print("Enter book id: ");
                int sBookId = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter title of book: ");
                String sTitle = sc.nextLine();


                System.out.print("Enter Author name: ");
                String sAuthor = sc.nextLine();

                System.out.print("Enter is Available: ");
                boolean sAvailable = sc.nextBoolean();
                sc.nextLine();

                System.out.print("Enter generic: ");
                String sgeneric = sc.nextLine();

                StoryBook storyBook = new StoryBook(sBookId,sTitle,sAuthor,sAvailable,sgeneric);
                books.add(storyBook);
                System.out.println("Successfully added");
                break;
            default:
                System.out.println("Invalid input.");
        }
    }

    public static void showBook(ArrayList<Book> books ){
        System.out.println("\n--- SHOW BOOK ---");
        //Display academic book

        if(books.isEmpty()){
            System.out.println("No Book Available");
            return;
        }

        for (int i = 0 ; i < books.size(); i++){
            System.out.print("-------" + (i+1) + "-------\n");
            books.get(i).displayBook();
        }

    }

    public static void registerUser(ArrayList<User> users , Scanner sc){

        System.out.println("\n--- REGISTER USER ---");
        System.out.print("1)Student\n2)Teacher\nWhich user you want to add: ");
        int uChoice = sc.nextInt();

        switch (uChoice){
            case 1:
                System.out.print("Enter user id: ");
                int sUserid = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter name: ");
                String sname = sc.nextLine();


                int sBorrowBook = 0;

                Student student = new Student(sUserid,sname,sBorrowBook);
                users.add(student);
                System.out.println("User registered successfully");
                break;
            case 2:
                System.out.print("Enter user id: ");
                int tUserid = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter name: ");
                String tname = sc.nextLine();

                int tBorrowBook = 0;

                Teacher teacher = new Teacher(tUserid,tname,tBorrowBook);
                users.add(teacher);
                System.out.println("User registered successfully");

                break;
            default:
                System.out.println("Invalid input");
        }

    }

    public static void borrowBooks(ArrayList<User> users , ArrayList <Book> books , Scanner sc){

        System.out.println("\n--- BORROW BOOK ---");

        // Check users
        if (users.isEmpty()) {
            System.out.println("No users found!");
            return;
        }

        // Display users
        System.out.println("\n--- USERS ---");
        for (int i = 0; i < users.size(); i++) {
            System.out.println("------- " + (i + 1) + " -------");
            users.get(i).displayUser();
        }

        // Select user
        System.out.print("\nSelect user: ");
        int userSelection = sc.nextInt();

        if (userSelection <= 0 || userSelection > users.size()) {
            System.out.println("Invalid user selection!");
            return;
        }

        User selectedUser = users.get(userSelection - 1);

        // Check books
        if (books.isEmpty()) {
            System.out.println("No books found!");
            return;
        }

        // Display books
        System.out.println("\n--- BOOKS ---");
        for (int i = 0; i < books.size(); i++) {
            System.out.println("------- " + (i + 1) + " -------");
            books.get(i).displayBook();
        }

        // Select book
        System.out.print("\nSelect book: ");
        int bookSelection = sc.nextInt();

        if (bookSelection <= 0 || bookSelection > books.size()) {
            System.out.println("Invalid book selection!");
            return;
        }

        Book selectedBook = books.get(bookSelection - 1);

        // ✅ Validation 1: Book availability
        if (!selectedBook.getisAvailable()) {
            System.out.println("Book is not available!");
            return;
        }

        // ✅ Validation 2: User borrow limit
        if (!selectedUser.canBorrow()) {
            System.out.println("User borrow limit reached!");
            return;
        }

        selectedUser.borrowBook();
        selectedBook.borrowBook();
    }

    public static void returnBook(ArrayList<User> users , ArrayList<Book> books , Scanner sc){

        System.out.println("\n--- RETURN BOOK ---");

        // Check users
        if (users.isEmpty()) {
            System.out.println("No users found!");
            return;
        }

        // Display users
        System.out.println("\n--- USERS ---");
        for (int i = 0; i < users.size(); i++) {
            System.out.println("------- " + (i + 1) + " -------");
            users.get(i).displayUser();
        }

        // Select user
        System.out.print("\nSelect user: ");
        int userSelection = sc.nextInt();

        if (userSelection <= 0 || userSelection > users.size()) {
            System.out.println("Invalid user selection!");
            return;
        }

        User selectedUser = users.get(userSelection - 1);

        // Check books
        if (books.isEmpty()) {
            System.out.println("No books found!");
            return;
        }

        // Display books
        System.out.println("\n--- BOOKS ---");
        for (int i = 0; i < books.size(); i++) {
            System.out.println("------- " + (i + 1) + " -------");
            books.get(i).displayBook();
        }

        // Select book
        System.out.print("\nSelect book: ");
        int bookSelection = sc.nextInt();

        if (bookSelection <= 0 || bookSelection > books.size()) {
            System.out.println("Invalid book selection!");
            return;
        }

        Book selectedBook = books.get(bookSelection - 1);

        // ✅ Validation 1: Book availability
        if (selectedBook.getisAvailable()) {
            System.out.println("Book is already available!");
            return;
        }

        // ✅ Validation 2: Increase User borrow limit

        selectedUser.returnBook();
        selectedBook.returnBook();

    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Book> books = new ArrayList<>();
        ArrayList<User> users = new ArrayList<>();

        int choice;
        do {
            System.out.println("\n=== MAIN MENU ===");
            System.out.print("1) Add Book" + "\n" + "2) Show Books" + "\n" + "3) Register User" + "\n" + "4) Borrow Book" + "\n" + "5) Return Book" + "\n" + "0) Exit\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice){
                case 1:
                    addBook(books , sc);
                    break;
                case 2:
                    showBook(books);
                    break;
                case 3:
                    registerUser(users , sc);
                    break;
                case 4:
                    borrowBooks(users,books, sc );
                    break;
                case 5:
                    returnBook(users,books, sc);
                    break;
                case 0:
                    System.out.println("Exit....");
                    break;
                default:
                    System.out.println("Invalid input");
            }
        }while (choice != 0);
    }
}
