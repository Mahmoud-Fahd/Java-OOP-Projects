package testcoins;
public class TestCoins {

    public static void main(String[] args) {
        
    Coins c1 = new Coins ();

    System.out.println("Adding 5 pennies, 9 nickels, 3 dimes and 1 quarters ");
    
    c1.addCoins(5, 9, 3, 1);
    
    c1.printTotalCoins();
    System.out.println("---------------------------");
    
    System.out.println("Adding more 3 pennies, 5 nickels, 1 dimes and 0 quarters ");
    c1.addCoins(3, 5, 1, 0);
    
    c1.printTotalCoins();
    System.out.println("---------------------------");
    }
    
}
