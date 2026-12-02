import java.util.Scanner;

public class Time {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the no of minutes");
        int min=sc.nextInt();
        System.out.println("Converting it into hours");
        int hours=min/60;
        int rem=min%60;
        System.out.println(hours+"hours  "+rem+" Minutes");
    }
    
}
