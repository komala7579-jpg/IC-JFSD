class Employee1 {
    private int employeeId;
    private String employeeName;
    private double salary;

    Employee1(int id, String name, double salary) {
        employeeId = id;
        employeeName = name;
        this.salary = salary;
    }

    int getEmployeeId() {
        return employeeId;
    }

    void setEmployeeId(int id) {
        employeeId = id;
    }

    String getEmployeeName() {
        return employeeName;
    }

    void setEmployeeName(String name) {
        employeeName = name;
    }

    double getSalary() {
        return salary;
    }

    void setSalary(double salary) {
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee1 e = new Employee1(101, "Komala", 35000);
        e.displayDetails();
    }
}