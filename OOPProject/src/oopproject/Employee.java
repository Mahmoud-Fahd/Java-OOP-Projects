package oopproject;

public class Employee {
    int Emp_Id;
    String ename; 
    String depart;
    double salary;
    double bonus;
    boolean resident;
    
    public Employee()
    {
    Emp_Id = 100;
    ename = "No Name"; 
    depart = "Not Assigned Yet";
    salary = 3000;
    bonus = 500;
    resident = true; 
    }
    
    public Employee (int id , String n)
    {
        Emp_Id = id;
        ename = n;
    }
    
    public Employee (int id , String n , boolean r )
    {
        this (id , n );
        resident = r;
    }
    
    public Employee(int id , String n , String d , double s , double b , boolean r)
    {
        this (id , n , r);
        depart = d ;
        salary = s;
        bonus = b;
    }
    
    public void set_salary(double s)
    {
        salary = s;
    }
    
    public void set_salary(double s , double b)
    {
        this.set_salary(s);
        bonus = b;
    }
    
    public void print_emp_data()
    {
        System.out.println("id : " + Emp_Id);
        System.out.println("ename : " + ename);
        System.out.println("depart : " + depart);
        System.out.println("salary : " + salary);
        System.out.println("bonus : " + bonus);
        System.out.println("resident : " + resident);
    }
    
}
