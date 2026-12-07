class Account{
    int accountNumber;
    String holderName;
    double balance;
    Account(int accountNumber,String holderName,double balance){
        this.accountNumber=accountNumber;
        this.holderName=holderName;
        this.balance=balance;
    }
    void display(){
        System.out.println("Account Number: "+accountNumber);
        System.out.println("Holder Name: "+holderName);
        System.out.println("Balance: "+balance);
    }
}
class SavingsAccount extends Account{
    SavingsAccount(int accountNumber,String holderName,double balance){
        super(accountNumber,holderName,balance);
    }
    void display(){
        System.out.println("Savings Account");
        super.display();
        System.out.println("Interest: "+(balance*5/100));
    }
}
class CurrentAccount extends Account{
    CurrentAccount(int accountNumber,String holderName,double balance){
        super(accountNumber,holderName,balance);
    }
    void display(){
        System.out.println("Current Account");
        super.display();
        System.out.println("Service Charge: "+(balance*2/100));
    }
}
class FixedDepositAccount extends Account{
    FixedDepositAccount(int accountNumber,String holderName,double balance){
        super(accountNumber,holderName,balance);
    }
    void display(){
        System.out.println("Fixed Deposit Account");
        super.display();
        System.out.println("Interest: "+(balance*7/100));
    }
}
public class AC{
    public static void main(String[] args){
        SavingsAccount s1=new SavingsAccount(101,"Komala",50000);
        CurrentAccount c1=new CurrentAccount(102,"Ravi",60000);
        FixedDepositAccount f1=new FixedDepositAccount(103,"Priya",100000);
        s1.display();
        System.out.println("----------------");
        c1.display();
        System.out.println("----------------");
        f1.display();
    }}