package sheet;

public class SavingAccount {
       
    private static double annualInterestRate = 0;
    private double savingBalance;
    
    public SavingAccount (double amount){
        savingBalance = amount;
    }
    
    public void calculateMonthlyInterest(){
                
        double M= (savingBalance * annualInterestRate )/12;
        savingBalance += M;       
    }
    
    public static void modifyInterestRate (double r){
        annualInterestRate = r;
    }

    public double getSavingBalance() {
        return savingBalance;
    }
    
}
