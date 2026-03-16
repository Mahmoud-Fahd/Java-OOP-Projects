package quiz3;
public class Professor extends Person{
    
    private String department;
    
    public Professor(String name,int id,String department){
        super(name,id);
        this.department = department;
    }
    
    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("Department: "+department);
    }

    public String getDepartment() {
        return department;
    }
    
    
}
