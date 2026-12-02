import java.util.Scanner;
public class AreaSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");
        System.out.println("Enter your choice:");
        int choice = sc.nextInt();
        switch(choice) {
            case 1:
                System.out.println("Enter radius:");
                double r = sc.nextDouble();
                System.out.println("Area of Circle: " + (3.14 * r * r));
                break;
            case 2:
                System.out.println("Enter length and breadth:");
                double l = sc.nextDouble();
                double b = sc.nextDouble();
                System.out.println("Area of Rectangle: " + (l * b));
                break;
            case 3:
                System.out.println("Enter base and height:");
                double base = sc.nextDouble();
                double h = sc.nextDouble();
                System.out.println("Area of Triangle: " + (0.5 * base * h));
                break;
            default:
                System.out.println("Invalid Choice");
        }
    }
}