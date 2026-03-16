package inheritancecar;

import java.util.ArrayList;
import java.util.List;
        
public class InheritanceCar {

    public static void main(String[] args) {
        
        ArrayList <Car> cars = new ArrayList<>();
        
        Car Car1 = new SecondHandCar("MAFA-1111", "BMW", 1000000, 1);
        SecondHandCar Car2 = new SecondHandCar("ALFA-1211", "MC", 1500000, 2);
        SecondHandCar Car3 = new SecondHandCar("MOFA-1131", "TESLA", 2000000, 3);
        Car Car4 = new SecondHandCar("SHFA-1114", "TOYOTA", 3000000, 4);
        SecondHandCar Car5 = new SecondHandCar("MPFA-5111", "BENZ", 4000000, 5);
        Car Car6 = new SecondHandCar("MUFA-1611", "HUNDA", 5000000, 6);
        
        cars.add(Car1);
        cars.add(Car2);
        cars.add(Car3);
        cars.add(Car4);
        cars.add(Car5);
        cars.add(Car6);
        
        System.out.println("---- Cars ----");
        for (Car c : cars){
            c.displyCars();
            System.out.println("------------------------------------ ");
        }
        System.out.println(" ");
        System.out.println("After delete some cars");
        System.out.println(" ");
        System.out.println("------------------------------------ ");
        
        Car2.setPrice(5000000);
        
        cars.remove(Car5);
        cars.remove(Car1);
        cars.remove(Car3);
        
        for (Car c : cars){
            c.displyCars();
            System.out.println("------------------------------------ ");
        }
    }
    
    
}
