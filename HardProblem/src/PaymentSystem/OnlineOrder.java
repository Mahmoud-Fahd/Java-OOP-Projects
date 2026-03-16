package PaymentSystem;

public class OnlineOrder implements Payable , Trackable{
    private String orderId;
    private String deliveryAddress;
    
    public OnlineOrder(String orderId, String deliveryAddress){
        this.orderId = orderId;
        this.deliveryAddress = deliveryAddress;
    }
    
    @Override
    public void processPayment(double amount){
        System.out.println("the order is paid and ready for shipping.");
    }
    
    @Override
    public void trackStatus(){
        System.out.println("the is on the way to "+deliveryAddress);
    }
}
