import java.util.Scanner;

public class GST {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the price");
        int price=sc.nextInt();
        System.out.println("Enter GST");
        int gst=sc.nextInt();
        int tax=(price*gst)/100;
        int Total=price+tax;
        System.out.println("Total"+Total);
    }
    
}
