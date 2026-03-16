package sheet;
import java.util.Scanner;
public class Sheet {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);       
//        Rectangle r1 = new Rectangle ();
//        
//        System.out.println("Default value");
//        System.out.println("Length = "+r1.getLength());
//        System.out.println("Width = "+ r1.getWidth());
//        System.out.println();
//        
//        r1.setLength(5.0);
//        r1.setWidth(2.0);
//        
//        System.out.println("Values after setting length , width"); 
//        System.out.println("Length = "+r1.getLength());
//        System.out.println("Width = "+ r1.getWidth());
//        System.out.println("Area = "+r1.calculateArea());
//        System.out.println("Perimeter = "+r1.calculatePerimeter());
//        System.out.println();
//        
//        r1.setLength(25);
//        r1.setWidth(25);

//******************************************************************************        
        
//        SavingAccount saver1 = new SavingAccount(2000.0);
//        SavingAccount saver2 = new SavingAccount(3000.0);
//        
//        SavingAccount.modifyInterestRate(0.04);
//        
//        for (int i = 1 ; i <= 12 ;i++)
//        {
//            saver1.calculateMonthlyInterest();                       
//            saver2.calculateMonthlyInterest();            
//        }
//        
//        System.out.println("Balance for saver1 = "+saver1.getSavingBalance());
//        System.out.println("-------------------");
//        System.out.println("Balance for saver2 = "+saver2.getSavingBalance());
//        System.out.println();
//        SavingAccount.modifyInterestRate(0.05);
//        System.out.println("Balance after modify interest rate");
//        
//        saver1.calculateMonthlyInterest();
//        System.out.println("Balance for saver1 = "+saver1.getSavingBalance());
//            
//        System.out.println("-------------------");
//            
//        saver2.calculateMonthlyInterest();
//        System.out.println("Balance for saver2 = "+saver2.getSavingBalance());
//      

//******************************************************************************

//        CallingByReference obj = new CallingByReference();
//        obj.number=1;
//        fun(obj);
//        System.out.println(obj.number);
//        input.close();

//******************************************************************************

//    int res = add(2,5);
//
//    Math n1 = new Math (2);
//    Math n2 = new Math (2);
//    //Math n4 = new Math ();
//   // Math n3 =n1.add(n2);
//    
//   // System.out.println("n3 = "+n3.value);
//    //System.out.println("n4 = "+n4.value);
////    n1 = n2;
////    if (n1 == n2 )
////    {
////        System.out.println("Equal");
////    }
////    else
////    {
////        System.out.println("Not Equal");
//    }
//
//        System.out.println(n1.add(n2));

//******************************************************************************

        input.close();
    }
    
    public static int add (int n1 , int n2)
    {
        int n3 = n1 +  n2;
        return n3 ;
    }
    
    //**************************************************************************
    
    
//    static void fun(CallingByReference n){
//        
//        n.number++;
    //}
}
