package association;

public class Departemnt {
    //Attributes:
    private int deptNo;
    private String deptName;
    
    //No parameter constractor:
    public Departemnt() {
    }
    
    //parameter constractor:
    public Departemnt(int deptNo, String deptName) {
        this.deptNo = deptNo;
        this.deptName = deptName;
    }
    
    //to String:
    @Override
    public String toString() {
        return "Departemnt{" + "deptNo=" + deptNo + ", deptName=" + deptName + '}';
    }

    //getter and setter:
    public int getDeptNo() {
        return deptNo;
    }

    public void setDeptNo(int deptNo) {
        this.deptNo = deptNo;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }
    
    
}
