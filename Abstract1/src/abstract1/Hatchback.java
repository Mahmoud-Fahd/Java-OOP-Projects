package abstract1;

public class Hatchback extends Car{
    
    @Override
    public void autoPilot(){
        System.out.println("Hatchback autoPilot");
    }
    
    @Override
    public void streamingServices(){
        System.out.println("Hatchback streamingServices");
    }
    
    @Override
    public void parkingSensors(){
        System.out.println("Hatchback parkingSensors");
    }
}
