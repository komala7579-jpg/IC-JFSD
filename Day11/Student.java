
class Student {
    int studentId;
    String name;
    String department;
    int mark1, mark2, mark3;

    Student(int studentId, String name, String department, int mark1, int mark2, int mark3) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    double calculatePercentage() {
        return calculateTotal() / 3.0;
    }

    void displayResult() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Mark 1: " + mark1);
        System.out.println("Mark 2: " + mark2);
        System.out.println("Mark 3: " + mark3);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.println("Percentage: " + calculatePercentage() + "%");

        if (mark1 >= 35 && mark2 >= 35 && mark3 >= 35) {
            System.out.println("Result: PASS");
        }
        else {
            System.out.println("Result: FAIL");
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student(101, "Komala", "AI&DS", 85, 90, 80);
        Student s2 = new Student(102, "Ravi", "CSE", 60, 30, 75);
        Student s3 = new Student(103, "Sandhya", "ECE", 70, 65, 80);

        System.out.println("Student 1 Details");
        s1.displayResult();

        System.out.println();

        System.out.println("Student 2 Details");
        s2.displayResult();

        System.out.println();

        System.out.println("Student 3 Details");
        s3.displayResult();
    }
}
