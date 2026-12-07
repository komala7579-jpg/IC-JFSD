
class Employee {
    int employeeId;
    String name;
    double basicSalary;
    String department;

    Employee(int employeeId, String name, double basicSalary, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
        this.department = department;
    }

    double calculateHRA() {
        return basicSalary * 20 / 100;
    }

    double calculateDA() {
        return basicSalary * 10 / 100;
    }

    double calculateGrossSalary() {
        return basicSalary + calculateHRA() + calculateDA();
    }

    double calculateDeduction() {
        return basicSalary * 5 / 100;
    }

    double calculateNetSalary() {
        return calculateGrossSalary() - calculateDeduction();
    }

    void displaySalary() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA: " + calculateHRA());
        System.out.println("DA: " + calculateDA());
        System.out.println("Gross Salary: " + calculateGrossSalary());
        System.out.println("Deduction: " + calculateDeduction());
        System.out.println("Net Salary: " + calculateNetSalary());
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Komala", 30000, "IT");
        Employee e2 = new Employee(102, "Ravi", 40000, "HR");
        Employee e3 = new Employee(103, "Sandhya", 25000, "Finance");

        System.out.println("Employee 1 Salary Report");
        e1.displaySalary();

        System.out.println();

        System.out.println("Employee 2 Salary Report");
        e2.displaySalary();

        System.out.println();

        System.out.println("Employee 3 Salary Report");
        e3.displaySalary();
    }
}
