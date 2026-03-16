package FinalChallenge;
import java.util.Scanner;

public class FinalChallenge {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
//        // Q2: String Array & Logic
//        String[] countries = {"Cairo","Sohag","Asuit"};    
//        System.out.println("Cities available to send "+countries[0]+", "+countries[1]+", "+countries[2]);
//        
//        // Q3: Object Creation
//        System.out.println("Enter one package and price package ");
//        Package p1 = new Package(input.nextDouble(),input.nextDouble());
//        System.out.println("The pice = "+p1.calculateCost());
//        
//        // Q4: String Tokenization
//        input.nextLine();
//        System.out.println("Enter (code / name) ");
//        String data = input.nextLine();
//        String[] part = data.split(" ");
//        System.out.println("Reciver name: "+part[1]);
//        
//        // Q5: Recursion call
//        System.out.println("Sum 1 to 5 = "+sum(5));

//        System.out.println("Enter number of student ");
//        int size = input.nextInt();
//        
//        int[] grades = new int [size];
//        
//        for (int i = 0 ; i < grades.length ; i++){
//            System.out.println("Enter the grade for student number "+(i+1));
//            grades[i] = input.nextInt();
//        }
//        
//        System.out.println("Average"+calcAverage(grades));
//        

        String[] name = {"Mahmoud","Ali","Mohamed","Belal","Ahmed"};
        System.out.println("-----------------------------------------");
        System.out.printf("%-10s %-10s","number","name\n");
        System.out.println("-----------------------------------------");
         
        for (int i = 0 ;i < name.length ; i++){ 
            System.out.printf("%-10d %-10s\n",(i+1),name[i]);
        }
    }
    
    // Q5: Recursive Method
    public static int sum(int n){
        if (n <= 1) return 1;
        return n + sum(n - 1);    
    }
    
    public static double calcAverage(int[] grades){
        double sum = 0;
        for (int x : grades){
            sum += x;
        }
        return sum / grades.length;
    }
}
