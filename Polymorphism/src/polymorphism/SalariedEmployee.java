package polymorphism;

public class SalariedEmployee extends Employee {
    private float bonus;
    protected int x;
    
    public SalariedEmployee(){
        
    }
    
    /**
     *
     */
    @Override
    public void print(){
        System.out.println("SalariedEmployee");
    }
    
    public float getBonus() {
        return bonus;
    }

    public void setBonus(float bonus) {
        this.bonus = bonus;
    }

    /**
     *
     * @return
     */
    @Override
    public float getSalary (){
        return super.getSalary() + bonus;
    }
    
    public SalariedEmployee(float bonus, String name, String address, String department, String email, float salary) {
        super(name, address, department, email, salary);
        this.bonus = bonus;
    }
    
//    public static void print (){
//        System.out.println("Sub class");
//    }
}
