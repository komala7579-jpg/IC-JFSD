<<<<<<< HEAD
import java.util.Scanner;
public class Largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        for(int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }
        int max = a[0];
        for(int i = 1; i < 5; i++) {
            if(a[i] > max)
                max = a[i];
        }
        System.out.println("Largest = " + max);
    }
}
=======
import java.util.*;
public class Largest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number");
        int a=sc.nextInt();
        System.out.println("second number");
        int b=sc.nextInt();
        System.out.println("third number");
        int c=sc.nextInt();
        if(a>b&&a>c){
            System.out.println("A is largest");
        }   else if(b>c){
            System.out.println("b is largest");
        }
        else{
            System.out.println("c is largest");
        }
     }
    
}
>>>>>>> 971305b3dfb46ccb10f793ee9a566f35734610e5
