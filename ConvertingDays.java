import java.util.*;
public class ConvertingDays {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number of days");
        int days=sc.nextInt();
        System.out.println("Days converted into weeks");
        int weeks=days/7;
        int rem=days%7;
        System.out.println(weeks+"Weeks  "  +rem+"Days");
        System.out.println("Days converted into years");
        int years=days/365;
        int rem1=days%365;
        System.out.println(years+"years   "  +rem1+"Days");

        
    }
}
