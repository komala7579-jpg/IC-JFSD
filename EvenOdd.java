<<<<<<< HEAD
import java.util.Scanner;
public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n % 2 == 0)
            System.out.println("Even");
        else
            System.out.println("Odd");
=======
class EvenOdd {
    public static void main(String[] args) {
       int n =4;

        System.out.println(n % 2 == 0 ? "Even Number" : "Odd Number");
>>>>>>> 971305b3dfb46ccb10f793ee9a566f35734610e5
    }
}