package inheritance_challenge;

public class Truck extends Vehicle{
    private double loadWeight;
    
    public Truck(String licensePlate, double basicFuelRate, double loadWeight){
        super(licensePlate,basicFuelRate);
        this.loadWeight = loadWeight;
    }
    
    @Override
    public double calculateFuelConsumtion(double distance){
        double baseResult = super.calculateFuelConsumtion(distance);       
        return baseResult + (baseResult * 0.05 * loadWeight);
    }

    public double getLoadWeight() {
        return loadWeight;
    }
    
    @Override
    public String getName(){
        return "Truck";
    }
    
}

