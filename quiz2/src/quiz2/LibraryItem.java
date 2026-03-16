package quiz2;

public class LibraryItem {
   //Attributes: 
   protected String title;
   protected int yearOfPublication;
   
   //Constractor:
   public LibraryItem(String title, int yearOfPublication){
       this.title = title;
       this.yearOfPublication = yearOfPublication;
   }
   
   //Method:
   public void displayItemData(){
       System.out.println("Title: "+title);
       System.out.println("Year of publication: "+yearOfPublication);
   }
}
