package quiz2;
import java.util.Scanner;
public class Quiz2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Book b1 = new Book("Mahmoud Fahd",300,"The Prayer",2018);
        
        System.out.println("--Display Book Data Item--");
        b1.displayBookData();
        
        System.out.println(" ");
        System.out.println("---------------------------------------");
        System.out.println(" ");
        
        VideoTape v1 = new VideoTape("Mahmoud Fahd",25,"The Prayer",2018);
        
        System.out.println("--Display VideoTape Data Item--");
        v1.displayVideoTapeData();
        
        System.out.println(" ");
        System.out.println("---------------------------------------");
        System.out.println(" ");
        
        int x , y;
        
        for (int i =1; i <= 100 ; i++){
            x = input.nextInt();
            y = input.nextInt();
            
            int z = power(x,y);
            
            System.out.println( x + " raised to the power "+ y +" = "+z);
        }
        
        input.close();
    }
    
    public static int power (int m , int n){
        int p=1;
        for (int i = 1; i <= n; i++){
            p *=m;
        }
        return p;
    }
    
}
