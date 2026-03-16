package alist;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class AList extends ArrayList {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
//        ArrayList <Integer> list1 = new ArrayList();  
//        
//        for (int i = 0 ; i < 5 ; i++){
//            int temp = input.nextInt();
//            if (!list1.contains(temp)){
//                list1.add(temp);
//            }
//        }
//        System.out.println("----- Example one ----- ");
//        System.out.println(list1);
//        System.out.println("----- Example two ----- ");
        /*
        ArrayList <Integer> list = new ArrayList(Arrays.asList(10,20,30,40,50));  
        int num ;
        
        do{
        System.out.println("1. Add element\n2. Remove element\n3. Print element\n4. Exit");
        System.out.println("--------------------------------");
        System.out.println("Enter your choice");       
        System.out.println("--------------------------------");
        
        num = input.nextInt();
        
        int number;
        
        switch (num){
            case 1 :  
                System.out.println("Enter number to add element");
                number = input.nextInt();
                list.add(number);
                System.out.println("Completed Add");
                System.out.println("--------------------------------");
                break;
                
            case 2 :
                System.out.println("Enter number to remove element");
                number = input.nextInt();
                list.remove((Integer)number);
                System.out.println("Completed Remove");
                System.out.println("--------------------------------");
                break;
                
            case 3 :
                System.out.println("Element of arraylist");
                System.out.println(list);
                System.out.println("--------------------------------");
                break;
                
            case 4 :
                System.out.println("Exit from system");
                System.out.println("--------------------------------");
                break;
            default :
                System.out.println("Invalid choice, please enter number from 1 to 4");
                        
         }
        }while (num  != 4);*/
        
//        ArrayList <Integer> list = new ArrayList();  
//        int num ;
//        
//        while (true){
//        System.out.println("1. Add element\n2. Remove element\n3. Print element\n4. Exit");
//        System.out.println("--------------------------------");
//        System.out.println("Enter your choice");       
//        System.out.println("--------------------------------");
//        
//        num = input.nextInt();
//        
//        int number;
//        
//        switch (num){
//            case 1 :  
//                System.out.println("Enter number to add element");
//                number = input.nextInt();
//                list.add(number);
//                System.out.println("Completed Add");
//                System.out.println("--------------------------------");
//                break;
//                
//            case 2 :
//                System.out.println("Enter number to remove element");
//                number = input.nextInt();
//                if (list.contains(number)){
//                list.remove((Integer)number);
//                System.out.println("Completed Remove");
//                }
//                else 
//                System.out.println("Number is not found");
//                System.out.println("--------------------------------");
//                break;
//                
//            case 3 :
//                System.out.println("Element of arraylist");
//                System.out.println(list);
//                System.out.println("--------------------------------");
//                break;
//                
//            case 4 :
//                return;                                                    
//         }
//        }

ArrayList <Integer> list = new ArrayList(Arrays.asList(10,20,30,40,50));  
list.subList(0, 2);
        System.out.println(list.subList(0, 2));
        
                                                              // 0  1  2  3  4  5  6  7 
//        ArrayList <Integer> list1 = new ArrayList(Arrays.asList(90,15,17,10,20,40,60,70));        
//        System.out.println("Min = " + Collections.min(list1));
//        System.out.println("Max = " + Collections.max(list1));
//        Collections.sort(list1);
//        System.out.println(list1);
//        System.out.println("--------------------------------");
//        Collections.sort(list1,Collections.reverseOrder());
//        System.out.println(list1);
//        ArrayList <Integer> list2 = new ArrayList(list1.subList(0, 5));
//        
//        list1.ensureCapacity(100); //increse capacity 
//        list1.trimToSize(); // remove the places is empty
//        
//        list1.forEach(el -> System.out.print(el + " - "));
//        System.out.println(" ");
//        System.out.println(list1.isEmpty());
//        list1.clear();
//        System.out.println(list1);
//        System.out.println(list1.isEmpty());
//        System.out.println(list1);
        
//        list2.retainAll(list1);
//        list2.retainAll(Arrays.asList(1,2));
//        list2.retainAll(Collections.singleton(1));
//        System.out.println(list2);
        
//        System.out.println(list.contains(50));
//        ArrayList  list1 = new ArrayList(Arrays.asList("21",'5',true,45));
//        list1.removeIf(num -> (Integer) num % 2 == 0 );
//        System.out.println(list1);
//        Object [] arr = new Object[5];
//        arr[0]=true;
//        arr[1]="Mahmoud";
//        arr[2]='M';
//        arr[3]=1;
//        arr[4]=1.5;
//        
//        for (Object el : arr){
//            System.out.println(el);
//        }
          
        
//        ArrayList <String> list1 = new ArrayList(Arrays.asList("A","B","C","A","C","D"));
//        AList arr = new AList();
//        arr.add(10);
//        arr.add(20);
//        arr.add(30);
//        arr.add(40);
//        arr.add(50);
//        arr.add(60);
//        arr.removeRange(0,4);
//        System.out.println(arr);
        
//        ArrayList <String> list2 = new ArrayList(Arrays.asList("A","B"));
//        list1.removeAll(Arrays.asList("A","D"));
//        list1.removeAll( list2);
//        list1.removeAll(Collections.singleton("A"));
//        System.out.println(list1);
//        ArrayList <Integer> list1 = new ArrayList(Arrays.asList(10,20,30));
//        list1.remove(new Integer (10));
//        list1.remove((Integer) 10);
//        list1.remove(Integer.valueOf(10));
//        System.out.println(list1);
//        list1.remove(0); // 20 30 
//        list1.remove(0); // 30
//        list1.remove(0); // []
//        System.out.println(list1);
        
//        System.out.println(list1.get(0));//10
//        list1.set(0, 66);
//        System.out.println(list1.get(0));//66
        
//        System.out.println(list1);
//        ArrayList <Integer> list2;
//        list2 = (ArrayList) list1.clone();
//        System.out.println(list2);
//        
//        list1.add(10);
//        list1.add(20);
//        list1.add(30);
//        
//        ArrayList <Integer> list2 = new ArrayList();
//        list2.add(10);
//        list2.add(50);
//        
//        list2.addAll(1,Arrays.asList(20,30,40));
//        
//        list2.addAll(list1);
//        System.out.println(list2);
        
        
//        list.add(list.size(),40);
//        
//        System.out.println(list);
        
//        int s = list.size();
//        for (int i = 0 ; i < s ; i++){
//            System.out.println(list.get(i));
//        }
//        
//        for (int num : list){
//            System.out.println(num);
//        }
//        
//        for (Integer num : list){
//            System.out.println(num);
//        }
    }
    
}

