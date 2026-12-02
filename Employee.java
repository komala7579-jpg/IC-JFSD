<<<<<<< HEAD
import java.util.Scanner;

public class Employee {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter basic salary");
        int basic=sc.nextInt();
        System.out.println("Enter the HRA");
        int hra=sc.nextInt();
        System.out.println("Enter the DA");
        int da=sc.nextInt();
        System.out.println("Employee's gross salary:"+(basic+hra+da));
    }
    
}
=======
class Employee {
    int employeeId;
    String employeeName;
    double basicSalary;

    Employee(int id, String name, double salary) {
        employeeId = id;
        employeeName = name;
        basicSalary = salary;
    }

    double calculateSalary() {
        return basicSalary;
    }
}

class Developer extends Employee {

    Developer(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 10 / 100);
    }

    public static void main(String[] args) {
        Developer d = new Developer(101, "Komala", 30000);

        System.out.println("Employee ID: " + d.employeeId);
        System.out.println("Employee Name: " + d.employeeName);
        System.out.println("Final Salary: " + d.calculateSalary());
    }
}
>>>>>>> 1a20e783ff655272ce784fbc7a0b68f252240b1c
