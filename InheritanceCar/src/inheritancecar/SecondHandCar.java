package inheritancecar;

public class SecondHandCar extends Car{
    
    private int numberOfOwners;
    
    public SecondHandCar(String regNumber, String make, double price, int numberOfOwners){
        super(regNumber,make,price);
        this.numberOfOwners = numberOfOwners;
    }
    
    public boolean hasPreviousOwner(){
//        if (numberOfOwners > 1)
//            return true;
//        else 
//            return false;
        return numberOfOwners > 1;

    }
    
    public int getNumberOfOwners(){
        return numberOfOwners;
    }
    
    
    public void dispalyCars(){
        super.displayCars();
        System.out.println("Number of registration: "+numberOfOwners);
    }
}
