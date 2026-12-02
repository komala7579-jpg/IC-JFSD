import java.util.Scanner;

public class Rem {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter numerator ");
        int num=sc.nextInt();
        System.out.println("enter denominator");
        int denom=sc.nextInt();
        if(denom!=0){
            int rem=num%denom;
            System.out.println("remainder:"+rem);
        } 
    }
    
}
