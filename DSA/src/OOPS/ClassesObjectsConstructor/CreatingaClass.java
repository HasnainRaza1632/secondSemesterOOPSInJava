package OOPS.ClassesObjectsConstructor;

class Student{
    int rollNumber;
    double marks;
    String name;
}

public class CreatingaClass {
    public static void main(String[] args) {
        Student student1  = new Student();

        student1.name = "Hasnain";
        student1.marks = 10;
        student1.rollNumber = 7408;

        System.out.println(student1.name);
        System.out.println(student1.marks);
        System.out.println(student1.rollNumber);
    }
}
