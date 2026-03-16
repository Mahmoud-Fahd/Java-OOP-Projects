package revision;
public class Course {
    
    private String courseName ;
    private int grade ;
    
    public Course (String n, int g)
    {
        courseName = n;
        grade = g;
    }
    
    public String getLetters ()
    { 
        if (grade >= 85)
            //System.out.println("A");
            return "A";
        else if (grade >= 75)
            //System.out.println("B");
            return "B";
        else if (grade >= 65)
            //System.out.println("C");
                return "C";
        else if (grade >= 50)
            //System.out.println("D");
                return "D";
        else 
            //System.out.println("F");
            return "F";
    }
    
    public void getInfo()
    {
        String letter  = this.getLetters();
        
        System.out.println("Name of course: "+courseName);
        System.out.println("Grade: "+grade);
        System.out.println("Lettes: "+letter);
    }
}
