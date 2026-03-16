package association;

public class Association {

    public static void main(String[] args) {
        Departemnt dept  = new Departemnt(123,"IT");
        Employee emp = new Employee (1234,5000,"Mahmoud","Fahd","Hussein","A","0110254815","Egyptian",2006,dept);
        
        System.out.println(emp);
    }
    
}
