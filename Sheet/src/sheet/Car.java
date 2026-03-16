package sheet;

public class Car {
    private String make;
    private String model;
    private int year;
    private double speed = 0;

    public Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public String getMake() {
        return make;
    }

    public int getYear() {
        return year;
    }

    public String getModel(){
        return model;
    }
    
    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }
    
    public void startEngine(){
        System.out.println(this.model+"Engine Is Runing");
    }
    
    public void accelerate(double increment){
        speed += increment;
    }
    
    public void brake(double decrement){
        speed -= decrement;
        if (speed < 0)
            speed = 0;
    }
}
