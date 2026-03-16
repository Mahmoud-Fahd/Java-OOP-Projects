package polymorphism;

public class HourlyEmployee extends Employee{
    private float workHourPrice;
    private int hourlyRate;
    
    public HourlyEmployee(){
        
    }
    
    /**
     *
     */
    @Override
    public void print(){
        System.out.println("HourlyEmployee");
    }

    public float getWorkOurPrice() {
        return workHourPrice;
    }

    public void setWorkOurPrice(float workOurPrice) {
        this.workHourPrice = workOurPrice;
    }

    public int getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(int hourlyRate) {
        this.hourlyRate = hourlyRate;
    }
    
    /**
     *
     * @return
     */
    @Override
    public float getSalary(){
        return workHourPrice * hourlyRate;
    }

    public HourlyEmployee(float workOurPrice, int hourlyRate, String name, String address, String department, String email, float salary) {
        super(name, address, department, email, salary);
        this.workHourPrice = workOurPrice;
        this.hourlyRate = hourlyRate;
    }
    
    
}
