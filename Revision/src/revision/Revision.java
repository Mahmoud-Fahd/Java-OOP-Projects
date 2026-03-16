package revision;
public class Revision {

    public static void main(String[] args) {
        Scanner x = new Scanner(System.in);
        Student s1 = new Student ();
        
        Student s2 = new Student ("Mohammed Ali ",244);
//        s1.setName("Mahmoud Fahd");
//        s1.setId(121);
//        
//        System.out.println(s1.getName());
//        System.out.println(s1.getId());
//        
//        System.out.println("-------------------");
//        
//        s2.printData();
        

//        Circle c1 = new Circle (5);
//        
//        System.out.println(c1.getArea());
//        System.out.println("-------------------");
//        System.out.println(c1.getCircumference());

//        Course c1 = new Course ("math",67);
//        Course c2 = new Course ("programming",99);
//        Course c3 = new Course ("physics",89);
//        
//        c1.getInfo();
//        System.out.println("-------------------");
//        c2.getInfo();
//        System.out.println("-------------------");
//        c3.getInfo();
//        System.out.println("-------------------");
        
        int [] grades = new int[5];
        
        for (int i =0 ; i < grades.length;i++)
        {
            int y;
            y = grades[i] = x.nextInt();
        }
    }
    
}
