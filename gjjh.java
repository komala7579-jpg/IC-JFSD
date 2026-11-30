public import java.util.Scanner;
public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        for(int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }
        int max = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for(int i = 0; i < 5; i++) {
            if(a[i] > max) {
                second = max;
                max = a[i];
            }
            else if(a[i] > second && a[i] != max) {
                second = a[i];
            }
        }
        if(second == Integer.MIN_VALUE)
            System.out.println("No second largest element");
        else
            System.out.println("Second Largest = " + second);
    }
} {
    
}
