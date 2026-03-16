package quiz3;
public class Person {
    
    private String name;
    private int id;
    
    public Person(String name , int id){
        this.name = name;
        this.id = id;
    }
    
    public void displayDetails(){
        System.out.println("Name: "+name);
        System.out.println("Id: "+id);
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }
    
    
}
