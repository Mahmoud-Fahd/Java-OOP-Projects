package pkgfinal;

public class Final {

    public static void main(String[] args) {
        final Student s1 = new Student(21245,"Ali",2005);
        
//        s1 = new Student(21245,"Ali",2005);
        Student s2 = new Student(21245,"Ali",2005);
        Student s3 = new Student(21245,"Ali",2005);
        Student s4 = new Student(21245,"Ali",2005);
//        s1.STUDENT_ID=232323;
//        s1.setSTUDENT_ID(5485415);
        System.out.println("s4 = "+s4.STUDENT_ID);
    }
    
}
