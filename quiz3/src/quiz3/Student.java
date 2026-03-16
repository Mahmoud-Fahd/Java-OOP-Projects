package quiz3;
public class Student extends Person{
    
    private String major;
    
    public Student(String name, int id, String major){
        super(name,id);
        this.major = major;
    }
    
    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("Major: "+major);
    }

    public String getMajor() {
        return major;
    }
    
    
}
