package testcoins;
public class Coins {

/*
    Attributes :
1 => PENNY = 1 cent
2 => NICKEL = 5 cents
3 => DIME = 10 cents
4 => QUARTER = 25 cents    
*/    
    
/*
    Methods :
1 => add coins 
2 => total of coins     
*/    
    
    int numPennies =0 ;
    int numNickies = 0 ;
    int numDime = 0 ;
    int numQuarter = 0 ;
    
    
    public void addCoins (int p , int n , int d , int q)
    {
    numPennies += p ;
    numNickies += n ;
    numDime += d ;
    numQuarter += q ;
    
    }
    
    public void printTotalCoins ()
    {
    int totalCoins = ( numPennies * 1 ) +
                     ( numNickies * 5 ) +
                     ( numDime * 10) +
                     ( numQuarter * 25) ;
    
    int dollars = totalCoins / 100 ;
    
    int cents = totalCoins % 100 ;
    
    System.out.println("Total value is: " + dollars + " dollar(s) and " + cents + " cent(s)");
    }
}
