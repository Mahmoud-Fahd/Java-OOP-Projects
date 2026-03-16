package testrationalnumber;
public class RationalNumber {

/*
        Attributes :
        1 => numerator
        2 => denomenator        
        
        Methods :
        1 => Enter new number 
        2 => Print formal         
        */
        
        // Attributes : 

        private int numerator ;
        private int denomenator ;
        
        //Methods :
        
        public void enterNumber (int n1 , int d1)
        {
        numerator = n1;
        denomenator = d1;
        }
        
        public double printFormal ()
        {
           double f = (double) this.numerator /this.denomenator;
           return f;
        }
        
//******************************************************************************

        public static int add (int a , int b)
        {
            return a + b ;
        }
        
        public static int subtract (int a , int b)
        {
            return a - b ;
        }
        
        public static int multiply (int a , int b)
        {
            return a * b ;
        }
        
}
