package pkginterface;

public class Interface {
    
    public static void interfceMethod(SelfDrivable s){
        s.drive();
    }
    
    public static void main(String[] args) {
//        SelfDrivable c1 = new CarV1();
        
        interfceMethod(new CarV1());
        interfceMethod(new CarV2());
    }
    
}
