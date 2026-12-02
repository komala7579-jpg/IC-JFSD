import java.util.Scanner;
public class Finalbill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the total bill amount");
        double bill = sc.nextDouble();
        System.out.println("Enter the discount percentage");
        int dis = sc.nextInt();
        double finalbill = bill - ((dis / 100.0) * bill);
        System.out.println("Final bill: " + finalbill);
    }
}