package PaymentSystem;

public class Freelancer implements Payable{
    private String name;
    private String jobTitle;
    
    public Freelancer(String name, String jobTitle){
        this.name = name;
        this.jobTitle = jobTitle;
    }
    
    @Override
    public void processPayment(double amount){
        System.out.println("the payment for "+ jobTitle + " has been sent to "+name);
    }
}
