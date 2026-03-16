package testrationalnumber;
import java.util.Scanner;
public class TestRationalNumber {

    static Scanner input = new Scanner (System.in);
    public static void main(String[] args) {
        
        int m;
        int d;
        
        System.out.println("Enter numerator");
        m = input.nextInt();
        System.out.println("Enter denomerator");
        d = input.nextInt();
        
        RationalNumber n1 = new RationalNumber();
        
        n1.enterNumber(m, d);
        
        System.out.println(n1.printFormal());
        
//******************************************************************************

        System.out.println(RationalNumber.add(12, 34));
        System.out.println(RationalNumber.subtract(12, 34));
        System.out.println(RationalNumber.multiply(12, 34));
    }
    
}
