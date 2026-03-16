package classdataapp;

public class DataArray {
    
    private Person []a;
    private int nElems;
    
    public DataArray(int maxSize){
        a = new Person[maxSize];
        nElems = 0;
    }
    
    public Person find(String searchName){
        int i ;
        for(i = 0 ; i< nElems ; i++){
            if (a[i].getLastName().equals(searchName)) break;
        }
        if ( i == nElems) return null;
        else return a[i];
    }
    
    public void insert(String firstName, String lastName, int age){
        a[nElems] = new Person( firstName,  lastName,  age);
        nElems++;
    }
    
    public boolean delete(String name){
        int i ;
        for( i = 0 ; i < nElems ; i++){
            if (a[i].getLastName().equals(name)) break;
        }
        
        if (i == nElems) return false;
        else {
            for (int j = i ; j< nElems ; j++){
                a[j] = a[j+1];
            }
            nElems--;
            return true;
        }
    }
    
    public void displayA(){
        for(int i = 0 ; i < nElems ; i++){
            a[i].displayPerson();
        }
    }
}
