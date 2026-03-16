package classdataapp;
import java.util.Scanner;

public class ClassDataApp {

    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        DataArray arr = new DataArray(100);
        
        arr.insert("Evans", "Patty", 24);
        arr.insert("Smith", "Lorraine", 37);
        arr.insert("Yee", "Tom", 43);
        arr.insert("Adams", "Henry", 63);
        arr.insert("Hashimoto", "Sato", 21);
        arr.insert("Stimson", "Henry", 29);
        arr.insert("Velasquez", "Jose", 72);
        arr.insert("Lamarque", "Henry", 54);
        arr.insert("Vang", "Minh", 22);
        arr.insert("Creswell", "Lucinda", 18);
        
        arr.displayA(); 
        
        String searchKey = "Stimson";
        
        Person Found = arr.find(searchKey);
        
        if (Found != null){
            System.out.println("Found");
            Found.displayPerson();
        }
        else{
            System.out.println("Can't find "+searchKey);
        }
        
        System.out.println("Deleting Smith, Yee, and Creswell");
        
        arr.delete("Smith");
        arr.delete("Yee");
        arr.delete("Creswell");
        
        arr.displayA();
    }
    
}
