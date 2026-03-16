package sheet;
public class Math {
    int value;

    public Math (){
        
    }
    
    public Math(int value) {
        this.value = value;
    }
    
//    public static Math add (Math n1 , Math n2)
//    {
//        Math n3 = new Math();
//        n3.value = n1.value +  n2.value;
//        return n3 ;
//    }
    
    public  Math add (Math n2)
    {
        Math n3 = new Math();
        n3.value = this.value +  n2.value;
        return n3;
    }
    
    public boolean isEqual (Math n2)
    {
        if(this.value == n2.value)
            return true ;
        else 
            return false;
    }
}
