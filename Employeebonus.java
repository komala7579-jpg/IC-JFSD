import java.util.Scanner;
public class Employeebonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter salary:");
        double salary = sc.nextDouble();
        System.out.println("Enter years of experience:");
        int years = sc.nextInt();
        double bonus;
        if(salary < 0 || years < 0)
            System.out.println("Invalid Input");
        else {
            if(years < 2)
                bonus = 0;
            else if(years <= 5)
                bonus = salary * 0.05;
            else
                bonus = salary * 0.10;
            System.out.println("Bonus: Rs. " + bonus);
            System.out.println("Total Salary: Rs. " + (salary + bonus));
        }
    }
}