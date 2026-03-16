package quiz2;

public class VideoTape extends LibraryItem{
    //Attributes:
    private String author;
    private int runTimeMinutes;
    
    //Constractor:
    public VideoTape(String author, int runTimeMinutes, String title, int yearOfPublication){
        super(title,yearOfPublication);
        this.author = author;
        this.runTimeMinutes = runTimeMinutes;
    }
    
    //Method:
    public void displayVideoTapeData(){
        super.displayItemData();
        System.out.println("Author: "+author);
        System.out.println("Run time minutes: "+runTimeMinutes);
    }   
}