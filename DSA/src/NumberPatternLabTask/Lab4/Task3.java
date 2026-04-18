package NumberPatternLabTask.Lab4;
class Course{
    private String courseName;
    private int courseID;
    protected int credits;

    Course(){}

    Course(String courseName , int courseID){
        this.courseName = courseName;
        this.courseID = courseID;
    }

    Course(String courseName , int courseID ,  int credits){
        this.courseID = courseID;
        this.courseName = courseName;
        this.credits = credits;
    }

    public void getDetails(){
        System.out.println("Course Name: " + courseName);
        System.out.println("Course ID: " + courseID);
    }
}
class Instructor extends  Course{

    private String instructorName;
    protected String departement;

    Instructor(String instructorName , String departement){
        this.instructorName = instructorName;
        this.departement = departement;
    }

    Instructor(String instructorName , String departement , String courseName , int courseID ,  int credits){
        super(courseName, courseID, credits);
        this.instructorName = instructorName;
        this.departement = departement;
    }

    @Override
     public void getDetails(){
        System.out.println("Instructor name: " + instructorName);
        super.getDetails();
    }
}

public class Task3 {
    public static void main(String[] args) {
        Instructor t1 = new Instructor("Sir Usama" , "Computer Science", "OOPS" , 74708 , 16);
        t1.getDetails();
    }
}
