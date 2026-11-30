import java.util.Scanner;
<<<<<<< HEAD
public class Smallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        for(int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }
        int min = a[0];
        for(int i = 1; i < 5; i++) {
            if(a[i] < min)
                min = a[i];
        }
        System.out.println("Smallest = " + min);
=======

class Smallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a <= b && a <= c)
            System.out.println(a + " is smallest");
        else if (b <= a && b <= c)
            System.out.println(b + " is smallest");
        else
            System.out.println(c + " is smallest");

        sc.close();
>>>>>>> 971305b3dfb46ccb10f793ee9a566f35734610e5
    }
}