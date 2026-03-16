package pkginterface;

public interface SelfDrivable {
    void destination(String d);
    void drive();
    default void newMethod(){
        
    }
    
}
