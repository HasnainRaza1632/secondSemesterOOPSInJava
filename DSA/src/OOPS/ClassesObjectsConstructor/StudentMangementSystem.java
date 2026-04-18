package OOPS.ClassesObjectsConstructor;
class StudentManagement{
    private int id;
    private int age;
    private String name;
    private double marks;

    //Constructor

    StudentManagement(int id , String name , int age , double marks){
        this.id = id ;
        this.marks = marks ;
        this.name = name;
        this.age = age;
    }

    //Getter 

    int getID(){
        return this.id;
    }

    String getName(){
        return this.name;
    }

    //Setter

    void setID(int id){
        this.id = id;
    }

    void setName(String name){
        this.name = name ;
    }

    //Display Details

    void display(){
        System.out.println("ID: " + this.id + "\nName: " + this.name + "\nAge: " + this.age + "\nMarks: " + this.marks);
    }

}
public class StudentMangementSystem {
    public static void main(String[] args) {

        //Creating an Object --> physical exsistance of a Class 
        //Class is a blueprint 

        StudentManagement s1 = new StudentManagement(74708, "Hasnain", 16, 83.3); 
        s1.setID(74701);
        s1.setName("Hasnain Raza");
        s1.display();


    }
}
