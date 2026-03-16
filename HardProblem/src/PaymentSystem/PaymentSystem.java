package PaymentSystem;

import java.util.ArrayList;

public class PaymentSystem {
    public static void main(String[] args) {
        ArrayList <Payable> paymentList = new ArrayList <>();
        
        paymentList.add(new OnlineOrder("OR123","Cairo - Al azhar university"));
        paymentList.add(new Subscription("courses",500.0));
        paymentList.add(new Freelancer("Mahmoud Fahd","IT Engineer"));
        
        for(Payable item : paymentList){
            item.processPayment(500.0);
            System.out.println("*-*-*-*-*-*-*-*-*");
            if (item instanceof Trackable){
                ((Trackable)item).trackStatus();
            }
        }
    }
}
