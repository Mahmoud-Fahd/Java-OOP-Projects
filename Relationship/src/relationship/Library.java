package relationship;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;


public class Library {
    ArrayList <Book> books = new ArrayList<>();
    
    public void addBook(Book b){
        books.add(b);
    }
    
    public Book findBook(String searchTitle){
        for (Book b : books){
            if (b.getTitle().equalsIgnoreCase(searchTitle)){
                return b;
            }            
        }
        return null;
    }
}
