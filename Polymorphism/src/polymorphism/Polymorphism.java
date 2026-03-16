package polymorphism;

public class Polymorphism {
    
    public static void main(String[] args) {
        
        Employee [] refArray = new Employee[]{new Employee(),new SalariedEmployee(),new DailyEmployee(),new HourlyEmployee()};
        
//        refArray [0] = new Employee();
//        refArray [1] = new SalariedEmployee();
//        refArray [2] = new DailyEmployee();
//        refArray [3] = new HourlyEmployee();
        
//        for (int i = 0 ;i<refArray.length;i++){
//            refArray[i].print();
//        }
        
        for (Employee e:refArray){
            //e.print();
            p(e);
        }
        
//        p(new SalariedEmployee());
//        Employee e1 = new SalariedEmployee();
//        e1.print();
        
//        SalariedEmployee e2 =new SalariedEmployee();
//        e1.print();
//        e2.print();
//        Employee e1 = new Employee ("Mahmoud","Cairo","SCE","m@gmail.com",1000);
//            System.out.println("E1 Salary = "+e1.getSalary());
//        e1 = new SalariedEmployee(200,"Ali","Cairo","SCE","m@gmail.com",1000);
//            System.out.println("E1 Salary = "+e1.getSalary());
//        e1 = new DailyEmployee(100,5,"Mohamed","Cairo","SCE","m@gmail.com",0);
//            System.out.println("E1 Salary = "+e1.getSalary());
//        e1 = new HourlyEmployee(5,30,"Ahmed","Cairo","SCE","m@gmail.com",0);
//            System.out.println("E1 Salary = "+e1.getSalary());
        
            //e1.x=3;
            
//        SalariedEmployee e2 = new SalariedEmployee(200,"Ali","Cairo","SCE","m@gmail.com",1000);
//        DailyEmployee e3 = new DailyEmployee(100,5,"Mohamed","Cairo","SCE","m@gmail.com",0);
//        HourlyEmployee e4 = new HourlyEmployee(5,30,"Ahmed","Cairo","SCE","m@gmail.com",0);
//        System.out.println("E1 Salary = "+e1.getSalary());
//        System.out.println("E2 Salary = "+e2.getSalary());
//        System.out.println("E3 Salary = "+e3.getSalary());
//        System.out.println("E4 Salary = "+e4.getSalary());
    }
    
    public static void p(Employee e){
        e.print();
    }
}
