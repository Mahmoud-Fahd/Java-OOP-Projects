package hierarchy;

public class Sphere extends ThreeDimensional{
    private double radius;
    
    public Sphere(double radius){
        this.radius = radius;
    }
    
    @Override
    public double getVolume(){
        return (4.0/3.0) * 3.14 * radius * radius * radius;
    }
    
    @Override
    public double getSurfaceArea(){
        return 4 * 3.14 * radius * radius;
    }
    
    @Override 
    public String getName(){
        return "Sphere";
    }
}
