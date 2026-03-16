package hierarchy;

public class Hierarchy {

    public static void main(String[] args) {
        Shape[] shapes = new Shape[7];
        
        Shape c1 = new Circle(5);
        Shape s1 = new Square(4);
        Shape r1 = new Rectangle(2.5,6);
        Shape t1 = new Triangle(3,4,3,5,6);
        Shape sp1 = new Sphere(4.5);
        Shape cu1 = new Cube(3);
        Shape cy1 = new Cylinder(3.5,4);
        
        shapes[0] = c1;
        shapes[1] = s1;
        shapes[2] = r1;
        shapes[3] = t1;
        shapes[4] = sp1;
        shapes[5] = cu1;
        shapes[6] = cy1;
        
        for(Shape s : shapes){
            if (s instanceof TwoDimensional){
                TwoDimensional td = (TwoDimensional) s;
                System.out.println("----- 2D Shapes -----");
                System.out.println("Shape: "+td.getName());
                System.out.println("2D Shape - Area = "+td.getArea());
                System.out.println("2D Shape - Perimeter = "+td.getPerimeter());
            }
            
            
            
            else if(s instanceof ThreeDimensional){
                ThreeDimensional thr = (ThreeDimensional)s;
                System.out.println("----- 3D Shapes -----");
                System.out.println("Shape: "+thr.getName());
                System.out.println("3D Shape - Volume = "+thr.getVolume());
                System.out.println("3D Shape - Surface Area = "+thr.getSurfaceArea());
        }
        }
    }
    
}
