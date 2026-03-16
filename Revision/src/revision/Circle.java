package revision;
public class Circle {
    
    private double r ;
    
    public Circle (double ra)
    {
        r = ra ;
    }
    
    public double getArea()
    {
        double area = (22.0/7.0)*r*r;
        return area;
    }
    
    public double getCircumference ()
    {
        double circum = 2 * (22.0/7.0) * r;
        return circum;
    }
}
