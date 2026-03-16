package sheet;

public class Rectangle {
    
    private double length = 1;
    private double width = 1;

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        if (length > 0 && length < 20)
            this.length = length;
        else 
            System.out.println("enter length bigger than 0 , less than 20");
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        if (width > 0 && width < 20)
            this.width = width;
        else 
            System.out.println("enter width bigger than 0 , less than 20");
    }
    
    public double calculateArea (){
         return length * width;
    }
    
    public double calculatePerimeter(){
        return 2 * (length + width);
    }
}
