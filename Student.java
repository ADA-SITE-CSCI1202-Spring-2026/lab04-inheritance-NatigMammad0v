package week06;

public class Student extends Person {
    
    private String studentId;
    
    public Student(String firstName, String lastName, String gender, String studentId) {
        super(firstName, lastName, gender);
        this.studentId = studentId;
    }
    
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String toString() {
        return super.toString() + " StudentID: " + studentId;
    }
    
    public boolean equals(Student s) {
        if (s == null) {
            return false;
        }
        
        if (!super.equals(s)) {
            return false;
        }
        
        return this.studentId.equals(s.studentId);
    }
    
    public static void main(String[] args) {
        Student s1 = new Student("Leyla", "Mammadova", "Female", "S123");
        Student s2 = new Student("Leyla", "Mammadova", "Female", "S124");
        
        System.out.println(s1.toString());
        System.out.println(s1.equals(s2));
    }
}
