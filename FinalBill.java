import java.util.Scanner;
public class FinalBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Electronics");
        System.out.println("2. Clothing");
        System.out.println("3. Grocery");
        int category = sc.nextInt();
        double price = sc.nextDouble();
        double discount = 0;
        switch(category) {
            case 1: discount = 10; break;
            case 2: discount = 20; break;
            case 3: discount = 5; break;
            default:
                System.out.println("Invalid category");
                return;
        }
        double bill = price - (price * discount / 100);
        System.out.println("Discount = " + discount + "%");
        System.out.println("Final Bill = " + bill);
    }
}