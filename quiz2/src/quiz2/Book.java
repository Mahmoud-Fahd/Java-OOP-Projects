package quiz2;

public class Book extends LibraryItem{
    //Attributes:
    private String author;
    private int numberOfPage;
    
    //Constractor:
    public Book(String author, int numberOfPage, String title, int yearOfPublication){
        super(title,yearOfPublication);
        this.author = author;
        this.numberOfPage = numberOfPage;
    }
    
    //Method:
    public void displayBookData(){
        super.displayItemData();
        System.out.println("Author: "+author);
        System.out.println("Number of page: "+numberOfPage);
    }
}
