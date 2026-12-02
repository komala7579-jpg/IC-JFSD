
import java.util.Scanner;
public class Totalprice {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the quantity");
        int quantity=sc.nextInt();
        System.out.println("Enter the unit price");
        double price=sc.nextDouble();
        double total=quantity*price;
        System.out.println("Total price: "+total);
    }
}
