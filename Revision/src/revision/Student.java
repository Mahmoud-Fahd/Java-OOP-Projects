package revision;
public class Student {
    
/*   Attribute :
    student name 
    student id 

method :
set name 
set id 
get name 
get id 
print data */
    
    private String name ;
    private int id ;
    
    public void setName (String n)
    {
        name = n;
    }
    
    public void setId (int i)
    {
        id = i;
    }
    
    public String getName ()
    {
       return name ;
    }
    
    public int getId ()
    {
       return id ;
    }
    
    public void printData ()
    {
        System.out.println("Name of student: "+name);
        System.out.println("Student Id: "+id);
    }
    
    public Student (String n , int i)
    {
        name = n;
        id = i;
    }
    
        public Student ()
    {
        name = "Mahmoud ";
        id = 123;
    }
    
}
