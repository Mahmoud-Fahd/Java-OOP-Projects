package hierarchy;

public class Cylinder extends ThreeDimensional{
    private double radius;
    private double height;
    
    public Cylinder(double radius, double height){
        this.height = height;
        this.radius = radius;
    }
    
    @Override
    public double getVolume(){
        return 3.14 * radius * radius * height;
    }
    
    @Override
    public double getSurfaceArea(){
        return 2 * 3.14 * radius * (radius + height);
    }
    
    @Override
    public String getName(){
        return "Cylinder";
    }
}
