public class DigitalWallet{
    int userId;
    String username;
    private double walletBalance;
    public DigitalWallet(int userId,String username,double walletBalance){
        this.userId=userId;
        this.username=username;
        this.walletBalance=walletBalance;
    }
    public void addMoney(double amount){
        if(amount>0){
            walletBalance=walletBalance+amount;
            System.out.println("Money Added Successfully");
            System.out.println("Added Amount: "+amount);
            System.out.println("Wallet Balance: "+walletBalance);
        }
        else{
            System.out.println("Invalid Amount");
        }
    }
    public void makePayment(double amount){
        if(amount>0&&amount<=walletBalance){
            walletBalance=walletBalance-amount;
            System.out.println("Payment Successful");
            System.out.println("Paid Amount: "+amount);
            System.out.println("Remaining Balance: "+walletBalance);
        }
        else{
            System.out.println("Invalid Amount or Insufficient Balance");
        }
    }
    public void display(){
        System.out.println("User ID: "+userId);
        System.out.println("Username: "+username);
        System.out.println("Wallet Balance: "+walletBalance);
    }
    public static void main(String[] args){
        DigitalWallet d1=new DigitalWallet(101,"Komala",1000);
        d1.display();
        d1.addMoney(500);
        d1.makePayment(300);
        d1.makePayment(2000);
        d1.display();
    }
}