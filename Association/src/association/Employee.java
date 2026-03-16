package association;

public class Employee {
    private int id;
    private float salary;
    private PersonalInformation personalInfo;
    private Departemnt dept;

    public Employee(int id, float salary, String firstName, String middleName, String lastName, String bloodGroub, String accountNumber, String nationality, int yearOfBirth, Departemnt dept) {
        this.id = id;
        this.salary = salary;
        this.personalInfo = new PersonalInformation(firstName,middleName,lastName,bloodGroub,accountNumber,nationality,yearOfBirth);
        this.dept = dept;
    }

    @Override
    public String toString() {
        return "Employee{" + "id=" + id + ", salary=" + salary + ", personalInfo=" + personalInfo + ", dept=" + dept + '}';
    }
    
    
}


