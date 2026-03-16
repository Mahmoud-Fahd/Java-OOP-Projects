package testgradebook;
public class GradeBook {
    /*
        Attributes :
        1 => subject 1
        2 => subject 2
        3 => subject 3
        
        Methods :
        1 => submit grade <=> constractor 
        2 => total 
        3 => the rate of appreciation
        */
        
        // Attributes :
        
        private double subject1 = 0 ;
        private double subject2 = 0 ;
        private double subject3 = 0 ;
                
        //Methods :
        
        public void submitGrade (double s1 ,double s2 ,double s3)
        {
        subject1 = s1 ;
        subject2 = s2 ;
        subject3 = s3 ;    
        }
        
        public double totalGrade ()
        {           
            double totalGrade = this.subject1 + this.subject2 + this.subject3;
            return totalGrade;
        }
        
        public void appreciation ()
        {
        double currentTotalGrade = this.totalGrade();
            
        if (currentTotalGrade >= 85)
        {
            System.out.println("Exellent");
        }    
        
        else if (currentTotalGrade >= 75 && currentTotalGrade < 85)
        {
            System.out.println("Very Good");
        }
        
        else if (currentTotalGrade >= 65 && currentTotalGrade < 75)
        {
            System.out.println("Good");
        }
        
        else if (currentTotalGrade >= 50 && currentTotalGrade < 65)
        {
            System.out.println("Accepted");
        }    
        
        else 
        {
            System.out.println("Fail");
        }
        
        }
}
