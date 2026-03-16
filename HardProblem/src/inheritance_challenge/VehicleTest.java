package inheritance_challenge;

import java.util.ArrayList;

public class VehicleTest {
    public static void main(String[] args) {
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        
        Vehicle v1 = new Truck("T123",20.0,2.0);
        Vehicle v2 = new ElectricCar("E456",15.0,0.80);
        
        vehicles.add(v1);
        vehicles.add(v2);
        
        for(Vehicle v : vehicles){
            if(v instanceof Truck){
                System.out.println("--- Truck properities --- ");
                System.out.println("Type: "+v.getName());
                System.out.println("License plate: "+v.getLicensePlate());
                System.out.println("Fuel consumtion of 300km "+v.calculateFuelConsumtion(300)+" Liter");
                System.out.println("---------------------");
            }
            else if(v instanceof ElectricCar){
                System.out.println("--- Electric car properities --- ");
                System.out.println("Type: "+v.getName());
                System.out.println("License plate: "+v.getLicensePlate());
                System.out.println("Fuel consumtion of 300km "+v.calculateFuelConsumtion(300)+" Liter");
                System.out.println("---------------------");
            }
        }

    }
    
    
}
