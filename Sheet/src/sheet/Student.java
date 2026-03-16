package sheet;

public class Student {
    
    private String name;
    private int id;
    private double gpa;
    
    public Student (String name){
        this.name = name;
    }
    
    public Student (String name, int id){
        this.name = name;
        this.id = id;
    }
    
    public Student (String name, int id, double gpa){
        this.name = name;
        this.id = id;
        this.gpa = gpa;
    }
    
    public void updateGPA(double newGrade){
        if (newGrade >= 0.0 && newGrade <=4.0 )
        {
            this.gpa = newGrade;
            System.out.println("The GPA Updated Successfully");
        }
        else
        {
            System.out.println("Invalid GPA, Please Try Again");
        }
    }
    
    public void  displayInfo(){
        System.out.println("Name Of Student: "+name);
        System.out.println("Student Id: "+id);
        System.out.println("Student GPA: "+gpa);
    }
}
