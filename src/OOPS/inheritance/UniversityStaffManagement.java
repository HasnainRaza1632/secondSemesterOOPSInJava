package OOPS.inheritance;

//Parent Class 
class Staff{
    protected int staffId;
    String name;
    int age;
    String department;
    
    //Constrtutor 
    Staff(int ID , String name , int age , String department){
        this.age = age ;
        this.department = department;
        this.name = name ;
        this.staffId = ID;
    }

    //methods
    void displayBasicInfo(){
        System.out.println("Staff ID: " + this.staffId +"\nName: " + this.name + "\nAge: " + this.age +"\nDepartment: " + this.department);
    }

    void updateDepartment(String newDepartment) {
        this.department = newDepartment;
    }

}

//Child class
class Teacher extends Staff{

    //Attributes --> Data Members
    String subject;
    protected double salary;
    int numberOfCourses;

    //Constrtutor
    Teacher(int ID , String name , int age , String department , String subject , double salary , int numberOfCourses){
        super(ID, name, age, department);

        this.subject = subject ;
        this.salary = salary ;
        this.numberOfCourses = numberOfCourses;
    }
    //Methods 

    void showTeacherDetails(){
        System.out.println("Staff ID: " + this.staffId +"\nName: " + this.name + "\nAge: " + this.age 
        + "\nDepartment: " + this.department + "\nSalary: " + this.salary 
        + "\nSubject: " + this.subject + "\nNumber of Courses: " + this.numberOfCourses);
    }

    void updateSalary(Double newSalary){
        this.salary = newSalary;
    }

}

//LabAssistant
class LabAssistant extends Staff{

    String labName;
    int workingHours;

    LabAssistant(int ID , String name , int age , String department,String labName , int workingHours){
        super(ID, labName, age, department);

        this.labName = labName;
        this.workingHours = workingHours;
    }

    //Method

    void showLabDetails(){
        System.out.println("Staff ID: " + this.staffId +"\nName: " + this.name + "\nAge: " 
        + this.age +"\nDepartment: " + this.department + "\nLab Name: " + this.labName +
    "\nWorking Hourse: " + this.workingHours);

    }
}

//AdminStaff
class AdminStaff extends Staff{
    String role;
    String officeNumber;

    //Constructor

    AdminStaff(int ID , String name , int age , String department , String role , String officeNumber){
        super(ID, name, age, department);

        this.role = role ;
        this.officeNumber = officeNumber;
    }
    //Methods

    void showAdminDetails(){
        System.out.println("Staff ID: " + this.staffId +"\nName: " + this.name + "\nAge: " 
        + this.age +"\nDepartment: " + this.department + "\nRole: " + this.role 
        + "\nOffice Number: " + this.officeNumber);
    }
}
public class UniversityStaffManagement {
    public static void main(String[] args) {
        Teacher t1 = new Teacher(7408, "Hasnain", 17 , "BSSE" , "Object-oriented-programing" , 100000 , 2);
        t1.showTeacherDetails();
    }
}
