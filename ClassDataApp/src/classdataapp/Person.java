package classdataapp;

public class Person {
    
    private String firstName;
    private String lastName;
    private int age;
    
    public Person(String lastName, String firstName, int age){
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }
    
    public void displayPerson(){
        System.out.println("First name: "+firstName);
        System.out.println("Last name: "+lastName);
        System.out.println("Age: "+age);
    }

    public String getLastName() {
        return lastName;
    }
    
    
}
