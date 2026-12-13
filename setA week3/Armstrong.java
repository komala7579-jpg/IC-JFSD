import java.util.Scanner;
public class Armstrong {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int n=sc.nextInt();
        int temp=n;
        int arm=0;
        while(n>0){
            int digit=n%10;
            arm=arm+(digit*digit*digit);
            n=n/10;
        }
        if(arm==temp){
            System.out.println("Armstrong");
        }
        else{
            System.out.println("Not a Armstrong");
        }
    }
}
