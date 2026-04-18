package OOPS.ClassesObjectsConstructor;

class Student2{
    float marks;
    int rollNumber;
    String name;

    //Creating a construtor that Is permiterrised
    //Constructor Always have same name as a class.
    Student2(String name , float marks , int rollNumber){ //Construtors is like a function that have no any return type
        this.marks = marks;
        this.name = name;
        this.rollNumber = rollNumber;
    }

    //Getter

    void diplayDetails(){
        System.out.print("Name: " + this.name + "\nRoll Number: " + this.rollNumber + "\nMarks: " + this.marks);
    }
}

public class constructors {
    public static void main(String[] args) {
        Student2 student1 = new Student2("Hasnain",83.0f,74708);

        student1.diplayDetails();
    }
}
