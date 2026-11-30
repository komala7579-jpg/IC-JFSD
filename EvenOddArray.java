import java.util.Scanner;
public class EvenOddArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        int even = 0, odd = 0;
        for(int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
            if(a[i] % 2 == 0)
                even++;
            else
                odd++;
        }
        System.out.println("Even = " + even);
        System.out.println("Odd = " + odd);
    }
}