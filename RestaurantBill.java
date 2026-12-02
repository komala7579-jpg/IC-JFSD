import java.util.Scanner;
public class RestaurantBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Idly - Rs.30");
        System.out.println("2. Dosa - Rs.50");
        System.out.println("3. Poori - Rs.40");
        System.out.println("4. Meals - Rs.100");
        System.out.println("5. Biryani - Rs.150");
        System.out.println("Enter your choice:");
        int choice = sc.nextInt();
        System.out.println("Enter quantity:");
        int quantity = sc.nextInt();
        switch(choice) {
            case 1:
                System.out.println("Total Bill: Rs. " + (30 * quantity));
                break;
            case 2:
                System.out.println("Total Bill: Rs. " + (50 * quantity));
                break;
            case 3:
                System.out.println("Total Bill: Rs. " + (40 * quantity));
                break;
            case 4:
                System.out.println("Total Bill: Rs. " + (100 * quantity));
                break;
            case 5:
                System.out.println("Total Bill: Rs. " + (150 * quantity));
                break;
            default:
                System.out.println("Invalid Choice");
        }
    }
}