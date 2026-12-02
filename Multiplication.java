import java.util.Scanner;

public class Multiplication {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number to get multiplication of that number");
        int n=sc.nextInt();
        for(int i=1;i<=10;i++){
            int m=n*i;
            System.out.println(n +"*"+ i +"="+ m);
        }
        sc.close();
    }
}
