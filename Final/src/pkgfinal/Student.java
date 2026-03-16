package pkgfinal;

public final class Student {
    final int STUDENT_ID;
    String name;
    int yearOfBearth;
    final static float DEGREE_OF_SUCCESS;
    
    //we can assigned value to any paramter is final key word with brackets or constractor
    
    static {
        DEGREE_OF_SUCCESS=50;
    }
    
//    {
//        System.out.println("Student Block");
//        STUDENT_ID=2525;
//    }
    
    public Student(){
        STUDENT_ID = 0;
    }
    
    public Student(final int STUDENT_ID,String name,int yearOfBearth){
        this.STUDENT_ID=STUDENT_ID;
        //System.out.println("Student Constractor");
        this.name=name;
        this.yearOfBearth=yearOfBearth;
    }
    
    
//    public void setSTUDENT_ID(int STUDENT_ID){
//        this.STUDENT_ID=STUDENT_ID;
//    }

    @Override
    final public String toString() {
        return "Student{" + "STUDENT_ID=" + STUDENT_ID + ", name=" + name + ", yearOfBearth=" + yearOfBearth + '}';
    }

    public String getName() {
        return name;
    }
    
    
}

//class GratuatedStudent extends Student{
//    @Override
//    public String toString() {
//        return "Student{" + "STUDENT_ID=" + STUDENT_ID + ", name=" + name + ", yearOfBearth=" + yearOfBearth + '}';
//    }
//}