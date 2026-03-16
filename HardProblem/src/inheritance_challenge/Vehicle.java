package inheritance_challenge;

public abstract class Vehicle {
    private String licensePlate;
    private double basicFuelRate;
    private static int vehicleCount = 0;
    
    public Vehicle (String licensePlate, double basicFuelRate){
        this.licensePlate = licensePlate;
        this.basicFuelRate = basicFuelRate;
        vehicleCount++; 
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public double getBasicFuelRate() {
        return basicFuelRate;
    }
    
    public double calculateFuelConsumtion(double distance){
        return distance * (basicFuelRate / 100);
    }
    
    public abstract String getName();
    
    public static void printSystemHealth(){
        System.out.println("\"System is running...\"");
        System.out.println("Total Vehicles Registered: " + Vehicle.vehicleCount);
    }
}
