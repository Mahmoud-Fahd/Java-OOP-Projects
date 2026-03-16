package quiz3;
public class Quiz3 {

    public static void main(String[] args) {
        Professor p1 = new Professor("Mahmoud Fahd",123,"SCE");
        Student s1 = new Student("Mahmoud",456,"IT");
        Person people[] = new Person[2];
        
        people[0] = p1;
        people[1] = s1;
        
        for (int i = 0 ; i<people.length ; i++){
            people[i].displayDetails();
        }
        
        System.out.println("-----------------------------");
                
        Professor p2 = new Professor("Mahmoud Fahd",123,"SCE");
        Course c1 = new Course("Programming Method",258369,p2);
        Student s6 = new Student("Ali",354,"IT");
        Student s2 = new Student("Mohamed",456,"CS");
        Student s3 = new Student("Ahmed",544,"FE");
        Student s4 = new Student("Belal",786,"BE");
        Student s5 = new Student("Ramy",786,"JS");
        
        c1.addStudent(s1);
        c1.addStudent(s2);
        c1.addStudent(s3);
        c1.addStudent(s4);
        c1.addStudent(s5);
        c1.addStudent(s6);
        
        printDataCourse(c1);
    }

    public static void printDataCourse(Course c){
        System.out.println(" --- Course Data --- ");
        System.out.println("Course Title: "+c.getCourseTitle());
        System.out.println("Course Code: "+c.getCourseCode());
        
        System.out.println("--- Instructor Data ---");        
        c.getPrimaryInstructor().displayDetails();
                
        System.out.println("--- Enrolled Students ---");
        for (int i = 0 ; i < c.getStudentCount() ; i++){
            System.out.print((i+1)+" - ");
            c.getStudents()[i].displayDetails();
            System.out.println("--------------------------");
        }
    }
    
}
