package myfirstoopproject;
public class Rectangle {
    
    private double length;
    private double width;
    
    public Rectangle ()
    {
    length = 10 ;
    width = 15 ;
    //System.out.println("a new room is created with 10 m length and 15 m width");
    }
    
    public void modifyObject (Rectangle r)
    {
        r.length=67;
        r.width=98;
    }
    
    public Rectangle add (Rectangle r)
    {
        Rectangle result = new Rectangle ();
        
        result.length = this.length + r.length;
        result.width = this.width + r.width;
        return result;
    }
    
    public Rectangle add (Rectangle room1 , Rectangle room2 )
    {
        Rectangle result = new Rectangle ();
        
        result.length = room1.length + room2.length;
        result.width = room1.width + room2.width;
        
        return result;        
    }
    
    public boolean isEqual (Rectangle obj2)
    {
        if (this.length == obj2.length && this.width == obj2.width)
            return true ;
        else 
            return false ;
    }
    
    public Rectangle (Rectangle sourceObject)
    {
        length = sourceObject.length;
        width = sourceObject.width;
    }
    
    public Rectangle (double l , double w)
    {
        length = l;
        width = w;
    }
    
    public void setlength(double l)
    {
    length = l;    
    }
    
    public void setwidth(double w)
    {
    width = w;    
    }
    
    public double getlength()
    {
        return length ;
    }
    
    public double getwidth()
    {
        return width ;
    }
    
    public double getarea()
    {
        return length * width ;
    }
    
    
}
