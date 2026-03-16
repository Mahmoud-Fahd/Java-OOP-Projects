package oopproject;
public class OOPProject {

    public static void main(String[] args) {
        
        Employee emp1 = new Employee(319,"Mohamed Ali","Accounting",5000,500,true);
        
        emp1.print_emp_data();
        
        System.out.println("****************************************************");
        
        emp1.set_salary(6000);
        emp1.print_emp_data();
        
        System.out.println("****************************************************");
        
        emp1.set_salary(7000, 700);
        emp1.print_emp_data();
        System.out.println("****************************************************");
        
    }
    
}
