package testgradebook;
public class TestGradeBook {

    public static void main(String[] args) {
        
        GradeBook student1 = new GradeBook();
        
        student1.submitGrade(95, 78, 83);        
        
        System.out.println(student1.totalGrade());
        
        student1.appreciation();
        
    }
    
}
