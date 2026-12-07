class Employee{
    int employeeId;
    String name;
    String department;
    Employee(int employeeId,String name,String department){
        this.employeeId=employeeId;
        this.name=name;
        this.department=department;
    }
}
class TeachingStaff extends Employee{
    String subject;
    int teachingHours;
    TeachingStaff(int employeeId,String name,String department,String subject,int teachingHours){
        super(employeeId,name,department);
        this.subject=subject;
        this.teachingHours=teachingHours;
    }
    void calculateSalary(){
        int salary=teachingHours*500;
        System.out.println("Teaching Staff Salary: "+salary);
    }
    void display(){
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Name: "+name);
        System.out.println("Department: "+department);
        System.out.println("Subject: "+subject);
        System.out.println("Teaching Hours: "+teachingHours);
        calculateSalary();
    }
}
class NonTeachingStaff extends Employee{
    String jobRole;
    int workingHours;
    NonTeachingStaff(int employeeId,String name,String department,String jobRole,int workingHours){
        super(employeeId,name,department);
        this.jobRole=jobRole;
        this.workingHours=workingHours;
    }
    void calculateSalary(){
        int salary=workingHours*300;
        System.out.println("Non-Teaching Staff Salary: "+salary);
    }
    void display(){
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Name: "+name);
        System.out.println("Department: "+department);
        System.out.println("Job Role: "+jobRole);
        System.out.println("Working Hours: "+workingHours);
        calculateSalary();
    }
}
public class Staff{
    public static void main(String[] args){
        TeachingStaff t1=new TeachingStaff(101,"Komala","CSE","Java",40);
        NonTeachingStaff n1=new NonTeachingStaff(102,"Ravi","Office","Clerk",40);
        System.out.println("Teaching Staff Details");
        t1.display();
        System.out.println("Non Teaching Staff Details");
        n1.display();
    }
}