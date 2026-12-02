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
