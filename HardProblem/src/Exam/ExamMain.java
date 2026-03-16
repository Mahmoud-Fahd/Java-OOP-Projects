package Exam;
import java.util.Scanner;

public class ExamMain {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Enter two number to calculate power");
        
        int x = input.nextInt();
        int y = input.nextInt();
        
        System.out.println("Power of "+x+" raise to "+y+" = "+power(x,y));
        
        System.out.println("-----------------------");
        
        System.out.println("Enter number to calculate factorial");
        
        int z = input.nextInt();
        
        System.out.println("the factorial of "+z+" = "+recursive(z));
        
        System.out.println("-----------------------");
        
        System.out.println("Enter number to calculate maclarin ");
        int v = input.nextInt();
        
        System.out.println("Maclarin identity of "+ v+ " = " + problemC(v));
        
        System.out.println("-----------------------");

        Time t1 = new Time(5,45,58);
        
        System.out.println("Hour "+t1.getHours());
        System.out.println("Minutes "+t1.getMinutes());
        System.out.println("Seconds "+t1.getSeconds());
        
        t1.tick();
        t1.printTime();
        
        t1.incrementMinutes();
        t1.printTime();
        
        t1.incrementHours();
        t1.printTime();
        
        t1.tick();
        t1.printTime();

        System.out.println("-----------------------");
        
        input.nextLine();
        
        System.out.println("Enter text to split and reverse it ");

        String text = input.nextLine();
        
        String[] parts = text.split(" ");
        
        for (int i = parts.length-1 ; i >= 0 ; i--){
            System.out.print(parts[i]+" ");
        }
        
        System.out.println("-----------------------");
        
    }
    
    public static double power(int x, int y){
        double power = 1;
        for (int i = 1 ; i <= y ; i++){
            power *=x;
        }
        return power;
    }
    
    public static double recursive(int x){
        if (x <= 1){
            return 1;
        }
        
        return x * recursive(x - 1);
        
//        int factorial = 1;
//        for(int j = 1 ; j <= x ; j++){
//            factorial *= j;
//        }
//        return factorial;
    }
    
    public static double problemC(int z){
        double y = 0 ;
        for (int k = 1 ; k <= 10 ; k++){
            y += (double)(power(z,k))/recursive(k);
        }
        return y;
    }
}
