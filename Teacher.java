package week06;

public class Teacher extends Person {
    
    private String department;
    private String[] courses;
    
    public Teacher(String firstName, String lastName, String gender,
                   String department, String[] courses) {
        super(firstName, lastName, gender);
        this.department = department;
        this.courses = courses;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public String[] getCourses() {
        return courses;
    }
    
    public void setCourses(String[] courses) {
        this.courses = courses;
    }
    
    public String toString() {
        String result = super.toString() + " Department: " + department + " Courses: ";
        
        for (int i = 0; i < courses.length; i++) {
            result += courses[i];
            if (i < courses.length - 1) {
                result += ", ";
            }
        }
        
        return result;
    }
    
    public boolean equals(Teacher t) {
        if (t == null) {
            return false;
        }
        
        if (!super.equals(t)) {
            return false;
        }
        
        if (!this.department.equals(t.department)) {
            return false;
        }
        
        if (this.courses.length != t.courses.length) {
            return false;
        }
        
        for (int i = 0; i < courses.length; i++) {
            if (!this.courses[i].equals(t.courses[i])) {
                return false;
            }
        }
        
        return true;
    }
    
    public static void main(String[] args) {
        String[] c1 = {"Math", "Physics"};
        String[] c2 = {"Math", "Physics"};
        
        Teacher t1 = new Teacher("Natig", "Mammadov", "Male", "Science", c1);
        Teacher t2 = new Teacher("Natig", "Mammadov", "Male", "Science", c2);
        
        System.out.println(t1.toString());
        System.out.println(t1.equals(t2));
    }
}
