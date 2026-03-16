package abstract1;

public class Abstract1 {

    public static void fun1 (SUV obj){
        obj.autoPilot();
    }
    
    public static void fun2 (Hatchback obj){
        obj.autoPilot();
    }
    
    public static void fun (Car obj){
        obj.autoPilot();
    }
    
    public static void main(String[] args) {
        
        Car car1 = new SUV(); 
        
        fun(car1);
        car1 = new Hatchback();
        fun(new Hatchback());
    }
    
}
