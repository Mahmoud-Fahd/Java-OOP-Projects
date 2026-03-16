package PaymentSystem;

public class Subscription implements Payable{
    private String serviceName;
    private double monthlyFee;
    
    public Subscription(String serviceName, double monthlyFee){
        this.serviceName = serviceName;
        this.monthlyFee = monthlyFee;
    }
    
    @Override
    public void processPayment(double amount){
        System.out.println("subscription has been renewed");
    }
}
