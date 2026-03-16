package quiz3;

import java.util.ArrayList;

public class Course {
    
    private String courseTitle;
    private int courseCode;
    private Professor PrimaryInstructor;
    private Student[] students;
    
    public Course (String courseTitle, int courseCode, Professor PrimaryInstructor){
        this.courseTitle = courseTitle;
        this.courseCode = courseCode;
        this.PrimaryInstructor = PrimaryInstructor;
        this.students = new Student[50];
    }
    
    private int studentCount = 0;
    
    public void addStudent( Student s){
        if (studentCount < students.length){
            students[studentCount]= s;
            studentCount++;
        }
        else{
            System.out.println("Course is full");
        }
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public int getCourseCode() {
        return courseCode;
    }

    public Professor getPrimaryInstructor() {
        return PrimaryInstructor;
    }

    public Student[] getStudents() {
        return students;
    }

    public int getStudentCount() {
        return studentCount;
    }
    
    
}
