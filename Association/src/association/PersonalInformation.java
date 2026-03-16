package association;

public class PersonalInformation {
    //Attributes:
    private String firstName;
    private String middleName;
    private String lastName;
    private String bloodGroub;
    private String accountNumber;
    private String nationality;
    private int yearOfBirth;
    
    //No parameter constractor:
    public PersonalInformation(){
        
    }
    
    //parameter constractor:
    public PersonalInformation(String firstName, String middleName, String lastName, String bloodGroub, String accountNumber, String nationality, int yearOfBirth) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.bloodGroub = bloodGroub;
        this.accountNumber = accountNumber;
        this.nationality = nationality;
        this.yearOfBirth = yearOfBirth;
    }
    
    //to String:
    @Override
    public String toString() {
        return "PersonalInformation{" + "firstName=" + firstName + ", middleName=" + middleName + ", lastName=" + lastName + ", bloodGroub=" + bloodGroub + ", accountNumber=" + accountNumber + ", nationality=" + nationality + ", yearOfBirth=" + yearOfBirth + '}';
    }
    
}
