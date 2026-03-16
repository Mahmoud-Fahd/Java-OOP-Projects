package inheritance;

public class Employee {
    
    protected String name;
    protected String emailAddress;
    protected String phone;
    protected String department;
    protected String address;
    protected int yearOfBearth;
    
    public Employee (){
        System.out.println("super class");
    }
    
    public Employee (String name,String emailAddress,String phone,String department,String address,int yearOfBearth){
        this.name = name;
        this.emailAddress = emailAddress;
        this.phone = phone;
        this.department = department;
        this.address = address;
        this.yearOfBearth = yearOfBearth;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getYearOfBearth() {
        return yearOfBearth;
    }

    public void setYearOfBearth(int yearOfBearth) {
        this.yearOfBearth = yearOfBearth;
    }

    @Override
    public String toString() {
        return "Employee{" + "name=" + name + ", emailAddress=" + emailAddress + ", phone=" + phone + ", department=" + department + ", address=" + address + ", yearOfBearth=" + yearOfBearth + '}';
    }
                                  
    
    
    
    
    
}

