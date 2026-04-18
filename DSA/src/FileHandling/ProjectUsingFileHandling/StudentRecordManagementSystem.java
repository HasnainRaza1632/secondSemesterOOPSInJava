package FileHandling.ProjectUsingFileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Student {
    private String studentName;
    private int studentID;
    private double studentMarks;

    //Constructor
    Student(int studentID , String studentName  , double studentMarks){
        this.studentID = studentID;
        this.studentMarks = studentMarks;
        this.studentName = studentName;
    }

    //getter

    public int getStudentID(){return this.studentID;}
    //setter

    public void setStudentID(int newid){this.studentID = newid;}
    public void setStudentName(String studentName){this.studentName = studentName;}
    public void setStudentMarks(double newMarks){this.studentMarks = newMarks;}

    @Override
    public String toString(){
        return studentID + "," + studentName + "," + studentMarks;
    }

    public void display(){
        System.out.println("Student ID: " + studentID);
        System.out.println("Student Name: " + studentName);
        System.out.println("Student marks: " + studentMarks);
    }
}

class FileHandling{
    public static final String fileName = "D:\\Code_playground\\Second_Semester\\secondSemesterOOPSInJava\\DSA\\src\\FileHandling\\Data\\report.txt";

    public static void saveToFile(List<Student> students){
        try(FileWriter fileWriter = new FileWriter(fileName)){
            for (Student s : students){
                fileWriter.write(s.toString());
                fileWriter.write("\n");
            }
        }catch (IOException exception){
            System.out.printf("Exception occur: %s" , exception.getMessage());
        }
    }

    public static List<Student> loadStudent(){
        List<Student> students = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))){
            String line;
            while((line = reader.readLine()) != null){
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                Double marks = Double.parseDouble(data[2]);
                students.add(new Student(id,name,marks));
            }
        }catch (IOException exception){
            System.out.printf("Exception occur: %s" , exception.getMessage());
        }

        return students;
    }
}

class InvalidInputException extends RuntimeException{
    public InvalidInputException(String message){
        super(message);
    }
}
public class StudentRecordManagementSystem {
    public static void main(String args[]) throws InvalidInputException{
        Scanner sc = new Scanner(System.in);

        int choice;
        do {
            System.out.print("1)Add student\n2)View Student\n3)Search Student\n4)Delete Student\n0)Exit\nEnter choice: ");
            choice = sc.nextInt();

            switch (choice){
                case 1:
                    addStudent(sc);
                    break;
                case 2:
                    viewStudent();
                    break;
                case 3:
                    System.out.print("Enter the Student id: ");
                    int searchID = sc.nextInt();
                    searchStudent(searchID);
                    break;
                case 4:
                    System.out.print("Enter the Student ID: ");
                    int deleteID = sc.nextInt();
                    deleteUser(deleteID);
                    break;
                case 0:
                    System.out.print("Exit......");
                    break;
                default:
                throw new InvalidInputException("Invalid input");
            }
        }while(choice != 0);
    }

    public static void addStudent(Scanner sc){
        List<Student> studentList = FileHandling.loadStudent();
        int idGenerator = studentList.size() + 100;
        System.out.println("Student ID number: " + idGenerator);
        int id = idGenerator;
        sc.nextLine();
        System.out.print("Enter the name of student: ");
        String studentName = sc.nextLine();
        System.out.print("Enter the marks: ");
        double marks = sc.nextDouble();
        studentList.add(new Student(id,studentName,marks));
        FileHandling.saveToFile(studentList);
        System.out.println("Successfully student added.");
    }

    public static void viewStudent(){
        List<Student> students = FileHandling.loadStudent();
        int count = 1 ;
        for(Student s: students){
            System.out.printf("---- Student %d-----\n", count);
            s.display();
            System.out.println();
            count++;
        }
    }

    public static void searchStudent(int searchid){
        List<Student> students = FileHandling.loadStudent();
        for (Student s : students){
            if(s.getStudentID() == searchid){
                s.display();
                System.out.println();
                return;
            }
        }
        System.out.println("Error: Student not found.");
    }

    public static void deleteUser(int deleteId){
        List<Student> students = FileHandling.loadStudent();
        for (Student s: students){
            if(s.getStudentID() == deleteId){
                students.remove(s);
            }
        }
        FileHandling.saveToFile(students);
        System.out.print("Student Successfully deleted.");
    }
}
