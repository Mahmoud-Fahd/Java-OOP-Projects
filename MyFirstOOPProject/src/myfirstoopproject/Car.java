package myfirstoopproject;
public class Car {
    
    private String maker ;
    private int model ;
    
    private static int noOfObject ;
    
    public Car ()
    {
       maker = "Honda";
       model = 2018;
       noOfObject++;
    }
    
    public Car (String m , int mo)
    {
        maker = m ;
        model = mo;
        noOfObject++;
        
    }
           
    public void setmaker (String m)
    {
        if (m == "Toyota" || m == "Honda")
        maker = m ;
        else 
            System.out.println("Invalid maker");
    }
    
    public void setmodel (int year)
    {
        if (year > 2010)
        model = year ;
        else 
        System.out.println("Invalid mpdel");    
    }
    
    public String getmaker ( )
    {
        return maker;
    }
    
    public int getmodel ( )
    {
        return model;
    }
    
    public static int printNoOfObject()
    {
        return noOfObject;
    }
}
