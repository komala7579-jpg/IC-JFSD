import java.util.Scanner;
class ShoppingCart{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double subtotal=0,gst,discount=0,finalBill;
        for(int i=1;i<=5;i++){
            System.out.print("Enter product "+i+" price: ");
            double price=sc.nextDouble();
            System.out.print("Enter quantity: ");
            int quantity=sc.nextInt();
            subtotal=subtotal+(price*quantity);
        }
        gst=subtotal*18/100;
        if(subtotal>3000){
            discount=subtotal*5/100;
        }
        finalBill=subtotal+gst-discount;
        System.out.println("Subtotal: "+subtotal);
        System.out.println("GST: "+gst);
        System.out.println("Discount: "+discount);
        System.out.println("Final Bill: "+finalBill);
    }
}