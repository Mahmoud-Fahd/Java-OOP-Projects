package inheritance_challenge;

public class ElectricCar extends Vehicle{
    private double batteryEfficiency;
    
    public ElectricCar(String licensePlate, double basicFuelRate, double batteryEfficiency){
        super(licensePlate,basicFuelRate);
        this.batteryEfficiency = batteryEfficiency;
    }
    
    @Override
    public double calculateFuelConsumtion(double distance){
        double baseResult = super.calculateFuelConsumtion(distance);       
        return baseResult * (1 - batteryEfficiency);
    }

    public double getBatteryEfficiency() {
        return batteryEfficiency;
    }
    
    @Override
    public String getName(){
        return "Electric car";
    }
}
