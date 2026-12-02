<<<<<<< HEAD
public class Student {
    public static void main(String[] args) {
        System.out.println("Name: Komala");
        System.out.println("Age: 20");
        System.out.println("Department: AI&DS");
=======
class Student {
    private int studentId;
    private String studentName;
    private double marks;

    Student(int id, String name, double m) {
        studentId = id;
        studentName = name;
        marks = m;
    }

    void setStudentId(int id) {
        studentId = id;
    }

    void getStudentId() {
        System.out.println("ID: " + studentId);
    }

    void setStudentName(String name) {
        studentName = name;
    }

    void getStudentName() {
        System.out.println("Name: " + studentName);
    }

    void setMarks(double m) {
        marks = m;
    }

    void getMarks() {
        System.out.println("Marks: " + marks);
    }

    void displayDetails() {
        getStudentId();
        getStudentName();
        getMarks();
    }

    public static void main(String[] args) {
        Student s = new Student(101, "Komala", 85.5);
        s.displayDetails();
>>>>>>> 971305b3dfb46ccb10f793ee9a566f35734610e5
    }
}