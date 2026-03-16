package inheritancecar;

public class Car {
    private String regNumber;
    private String make;
    private double price;
    
    public Car(String regNumber, String make, double price){
        this.regNumber = regNumber;
        this.make = make;
        this.price = price;
    }
    
    public void setPrice(double newPrice){
        price = newPrice;
    }
    
    public double getPrice(){
        return price;
    }
    
    public String getMake(){
        return make;
    }
    
    public String getRegNumber(){
        return regNumber;
    }
    
    public void displayCars(){
        System.out.println("Registration number: "+regNumber);
        System.out.println("Make: "+make);
        System.out.println("Price: "+price);
    }
}
