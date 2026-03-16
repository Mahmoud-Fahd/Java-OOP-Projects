package abstract1;

public abstract class Car {
    
    float height;
    float weight;
    int numberOfWheels;

    public Car(float height, float weight, int numberOfWheels) {
        this.height = height;
        this.weight = weight;
        this.numberOfWheels = numberOfWheels;
    }
    
    public Car(){
        
    }
    
    public float getHeight(){
        return height;
    }
    
    public void setHeight(float height){
        this.height = height;
    }
    
    public float getWeight(){
        return weight;
    }
    
    public void setWeight(float weight){
        this.weight = weight;
    }
    
    public int getNumberOfWheels(){
        return numberOfWheels;
    }
    
    public void setNumberOfWheels(int NumberOfWheels){
        this.numberOfWheels = NumberOfWheels;
    }
    
    public abstract void autoPilot();
    public abstract void streamingServices();
    public abstract void parkingSensors();
}
