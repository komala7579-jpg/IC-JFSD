class DeliveryEmployee{
    int employeeId;
    String name;
    double baseSalary;
    DeliveryEmployee(int employeeId,String name,double baseSalary){
        this.employeeId=employeeId;
        this.name=name;
        this.baseSalary=baseSalary;
    }
    double calculateSalary(){
        return baseSalary;
    }
}
class FullTimeDeliveryEmployee extends DeliveryEmployee{
    double allowance;
    FullTimeDeliveryEmployee(int employeeId,String name,double baseSalary,double allowance){
        super(employeeId,name,baseSalary);
        this.allowance=allowance;
    }
    double calculateSalary(){
        return baseSalary+allowance;
    }
    void display(){
        System.out.println("Full Time Employee");
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Name: "+name);
        System.out.println("Base Salary: "+baseSalary);
        System.out.println("Allowance: "+allowance);
        System.out.println("Total Salary: "+calculateSalary());
    }
}
class PartTimeDeliveryEmployee extends DeliveryEmployee{
    int deliveries;
    double amountPerDelivery;
    PartTimeDeliveryEmployee(int employeeId,String name,double baseSalary,int deliveries,double amountPerDelivery){
        super(employeeId,name,baseSalary);
        this.deliveries=deliveries;
        this.amountPerDelivery=amountPerDelivery;
    }
    double calculateSalary(){
        return baseSalary+(deliveries*amountPerDelivery);
    }
    void display(){
        System.out.println("Part Time Employee");
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Name: "+name);
        System.out.println("Base Salary: "+baseSalary);
        System.out.println("Deliveries: "+deliveries);
        System.out.println("Total Salary: "+calculateSalary());
    }
}
public class Delivery{
    public static void main(String[] args){
        FullTimeDeliveryEmployee f1=new FullTimeDeliveryEmployee(101,"Komala",15000,3000);
        PartTimeDeliveryEmployee p1=new PartTimeDeliveryEmployee(102,"Ravi",2000,50,100);
        f1.display();
        p1.display();
    }
}