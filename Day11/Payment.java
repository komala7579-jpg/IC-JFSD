interface PaymentGateway{
    void makePayment();
    void refundPayment();
}
class UPI implements PaymentGateway{
    public void makePayment(){
        System.out.println("UPI Payment Successful");
        System.out.println("Transaction Amount: Rs.1000");
    }
    public void refundPayment(){
        System.out.println("UPI Refund Successful");
    }
}
class CreditCard implements PaymentGateway{
    public void makePayment(){
        System.out.println("Credit Card Payment Successful");
        System.out.println("Transaction Amount: Rs.2000");
    }
    public void refundPayment(){
        System.out.println("Credit Card Refund Successful");
    }
}
class DebitCard implements PaymentGateway{
    public void makePayment(){
        System.out.println("Debit Card Payment Successful");
        System.out.println("Transaction Amount: Rs.1500");
    }
    public void refundPayment(){
        System.out.println("Debit Card Refund Successful");
    }
}
public class Payment{
    public static void main(String[] args){
        PaymentGateway p;
        p=new UPI();
        p.makePayment();
        p.refundPayment();
        p=new CreditCard();
        p.makePayment();
        p.refundPayment();
        p=new DebitCard();
        p.makePayment();
        p.refundPayment();
    }
}