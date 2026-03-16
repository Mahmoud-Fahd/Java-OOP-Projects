package relationship;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;
public class Relationship {

    public static void main(String[] args) {
        
        Library myLibrary = new Library();
        
        Book book1 = new Book("The Prayer","Mahmoud Fahd","121-314");
        Book book2 = new Book("The Fast","Mahmoud Fahd","121-866");
        Book book3 = new Book("The Zakat","Mahmoud Fahd","121-514");
        Book book4 = new Book("The Hagg","Mahmoud Fahd","121-574");
        Book book5 = new Book("Java Basics", "Ahmed", "123-ISBN");
        Book book6 = new Book("Python Pro", "Sara", "456-ISBN");
        
        myLibrary.addBook(book1);
        myLibrary.addBook(book2);
        myLibrary.addBook(book3);
        myLibrary.addBook(book4);
        myLibrary.addBook(book5);
        myLibrary.addBook(book6);
        
        Book myResult = myLibrary.findBook("The Hagg");
        if (myResult != null){
            myResult.displayBook();
        }
        else{
            System.out.println("Book not found");
        } 
           
    }
    
}
