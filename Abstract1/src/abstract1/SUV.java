package abstract1;

public class SUV extends Car{
    
    @Override
    public void autoPilot(){
        System.out.println("SUV autoPilot");
    }
    
    @Override
    public void streamingServices(){
        System.out.println("SUV streamingServices");
    }
    
    @Override
    public void parkingSensors(){
        System.out.println("SUV parkingSensors");
    }
}
