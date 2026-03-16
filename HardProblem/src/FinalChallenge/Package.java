package FinalChallenge;

// Q1: Class Design
public class Package {
    
    private double weight;
    private double pricePerKg;
    
    public Package(double weight, double pricePerKg){
        if (weight < 0){
            this.weight = 1;
        }
        else {
            this.weight = weight;
        }
        
        this.pricePerKg = pricePerKg;
    }
    
    public double calculateCost (){
        return weight * pricePerKg;
    }
}
