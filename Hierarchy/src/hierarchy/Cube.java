package hierarchy;

public class Cube extends ThreeDimensional{
    private double side;
    
    public Cube(double side){
        this.side = side;
    }
    
    @Override
    public double getVolume(){
        return side * side * side;
    }
    
    @Override
    public double getSurfaceArea(){
        return 6 * side * side;
    }
    
    @Override
    public String getName(){
        return "Cube";
    }
}
