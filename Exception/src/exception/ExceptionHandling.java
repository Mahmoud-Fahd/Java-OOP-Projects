package exception;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class ExceptionHandling {

    public static void main(String[] args) {
//        try
//        {int []Arr = new int[]{1,2,3};
//        System.out.println(Arr[5]);
//        }
//        catch(ArrayIndexOutOfBoundsException e){
//        System.out.println(e);    
//        }
//        
//        System.out.println("1");
//        
//        System.out.println(" ");
//        try{int []Arr = null;
//        System.out.println(Arr[5]);
//        }catch(NullPointerException e){
//        System.out.println(e);    
//        }
//        
//        System.out.println("2");
//        
//        System.out.println(" ");
//        
//        try {int val = Integer.parseInt("Mahmoud");
//        }catch(NumberFormatException e){
//            System.out.println(e);
//        }
//        System.out.println("3");
//        
//        System.out.println(" ");
//        
//        try{
//        int x = 5/0;
//        System.out.println("4");
//        System.out.println("4");
//        System.out.println("4");
//        System.out.println("4");
//        System.out.println("4");
//        System.out.println(x);}
//        catch(ArithmeticException e){
//            System.out.println(e);
//        }
//        System.out.println("4");
//        
//        System.out.println("");
//        
//        try
//        {int []arr = new int[]{1,2,3};        
//            arr[5] = 7/0;
//        }
//        catch(ArrayIndexOutOfBoundsException | ArithmeticException e){
//            System.out.println("ArrayIndexOutOfBoundsException | ArithmeticException");    
//        }
//    
//        catch(Exception ex){
//            System.out.println("Exception");
//        }
////        catch(ArithmeticException e){
////            System.out.println(e);
////        }
//        
//        System.out.println("");

//        try
//        {
//            int []Arr = new int[]{1,2,3};
//            System.out.println(Arr[5]);
//        }
//        catch(ArrayIndexOutOfBoundsException e){
//            System.out.println(e); 
////            return;
//            System.exit(0);
//        }
//        finally{
//            System.out.println("Finally");
//        }
//
//        //System.out.println(getNumber());

        readFile("D:\\1ST-First Semester\\Circuits\\1-مذكرات الدكتور.");
    }
    
    public static void readFile(String filePath){
        try {
            FileReader reader = new FileReader(filePath);
        } catch (FileNotFoundException ex) {
            //System.getLogger(ExceptionHandling.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            System.out.println(ex);
        }
    }
    
    public static int getNumber(){
        try{
            return 1;
        }
        catch(Exception ex){
            return 2;
        }
        finally{
            return 3;
        }
    }
}
