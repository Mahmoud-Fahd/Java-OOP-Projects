package inheritance;

public class Developer extends Employee {

    protected String projectName;
    
    public String getProjectName (){
        return projectName;
    }
    
    public void setProjectName (String projectName){
        this.projectName = projectName;
    }
    
    public Developer (){
        System.out.println("sub class");
    }
    
    public Developer (String name,String emailAddress,String phone,String department,String address,int yearOfBearth,String projectName){
        super(name,emailAddress,phone,department,address,yearOfBearth);
        this.projectName = projectName;
    }

    @Override
    public String toString() {
        return "Developer{" + "projectName=" + projectName + '}';
    }
                                  
    
    
    
}
