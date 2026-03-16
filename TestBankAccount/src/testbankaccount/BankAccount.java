package testbankaccount;

public class BankAccount {

/* 
methods :
1 => Creat new account 
2 => Deposit process
3 => Withdrawal process

Attributes 
1 => Name of the owner 
2 => The account number
3 => The balance     
*/
    
    private String nameOwner;
    private int accountNumber;
    private double balance;
    
    public BankAccount(String n , int ac , double b)
            {
            nameOwner = n;
            accountNumber = ac;
            balance = b;
            }
    
    //ال constructor أفضل بكثير
    /*public void setAccount (String n , int ac , double b)
    {
            nameOwner = n;
            accountNumber = ac;
            balance = b;
    }*/
    
    public double withdrawal (double w)
    {
        if (w < 0 )
        {
            System.out.println("Wrong Process");
            return balance;
        }
        
        else if (w > balance )
        {
            System.out.println("Wrong Process"); 
            return balance;
        }
        
        
        //else if ( w >= balance )
        {
            balance -= w ;
            System.out.println("Right Process");
            System.out.println("Withdrawal = " + w);
            System.out.println("The balance = "+balance);
            return balance;
        }
        
    }
    
    public double deposit (double d)
    {
        if ( d <= 0 )
        {
            System.out.println("Wrong Process");
            return balance;
        }
        
        balance += d ;
        System.out.println("Right Process");
        System.out.println("deposit = " + d);
        System.out.println("The balance = "+balance);
        return balance ;
    }
    
    
    //هذه الدالة خطيرة في البنوك تسمح بتغيير رقم الحساب و دا صعب شوية في البنوك
    /*public void setName (String n)
    {
        nameOwner = n;
    }*/
    
    
    //هذه الدالة خطيرة في البنوك تسمح بتغيير رقم الحساب و دا صعب شوية في البنوك
    /*public void setAccountNo (int no)
    {
        accountNumber = no;
    }*/
    
    
    // هذه الدالة خطيرة في البنوك تسمح بتغيير الرصيد 
    /*public void setBalance (double b)
    {
        balance = b;
    }*/
    
    public String getName ()
    {
        return nameOwner ; 
    }
    
    public int getAccountNo ()
    {
        return accountNumber ;
    }
    
    public double getBalance ()
    {
        return balance ;
    }
    
    public void printData ()
    {
        System.out.println("Name of the owner: " + nameOwner);
        System.out.println("The account number: " + accountNumber);
        System.out.println("The balance: " + balance);
    }
    
}
