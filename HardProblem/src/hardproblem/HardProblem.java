package hardproblem;

public class HardProblem {

    public static void main(String[] args) {
        
        System.out.println(" --- Exercise 1 --- ");
        
        int[] nums = {0, 1, 0, 3, 12};
        
        moveZeroes(nums);
        
        for (int i = 0 ; i < nums.length ; i++){
            System.out.print(" "+nums[i]+"  ");
        }
        
        System.out.println(" ");
        
        System.out.println(" --- Exercise 2 --- ");
        
        int [] salaries = {4000,2000,1000,3000,5000};
        
        System.out.println("The average of salaries = "+average(salaries));
    }
    
    public static void moveZeroes(int [] arr){
        int insertPos = 0;
        for (int i = 0 ; i < arr.length ; i++){
            if (arr[i] != 0){
                arr[insertPos] = arr[i];
                insertPos++;
            }
        }
        
        while (insertPos < arr.length){
            arr[insertPos] = 0;
            insertPos++;
        }
    }
    
    public static double average(int[] salaries){
        int sum = 0;
        int max = salaries[0];
        int min = salaries[0];
        
        for (int i = 0 ; i < salaries.length ; i++){
            sum += salaries[i];
            
            if(salaries[i] >= max) max = salaries[i];
            if(salaries[i] <= min) min = salaries[i];
        }
        
        return (double)(sum - max - min)/(salaries.length - 2);
        
//        for (int i = 0 ; i < salaries.length ; i++){
//            if (salaries[i] >= max){
//                max = salaries[i];
//            }
//            else{
//                max = max;
//            }
//        }
//        for (int j = 0 ; j < salaries.length ; j++){
//            if (salaries[j] <= min){
//                min = salaries[j];
//            }
//            else{
//                min = min;
//            }
//        }
//        
//        for (int k = 0 ; k < salaries.length ; k++){
//            sum += salaries[k];
//        }
//        
//        return (double)(sum - max - min)/(salaries.length - 2);
       
    }
    
}
