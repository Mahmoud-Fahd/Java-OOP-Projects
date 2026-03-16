package hierarchy;

public class Rectangle extends Quadrilateral{
    private double width,height;
    
    public Rectangle(double width, double height){
        this.height = height;
        this.width = width;
    }
    
    @Override
    public double getArea(){
        return width * height;
    }
    
    @Override
    public double getPerimeter(){
        return 2 * ( width + height );
    }
    
    @Override
    public String getName(){
        return "Rectangle";
    }
}
