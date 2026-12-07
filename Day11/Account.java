
class BankAccount {
    int accountNumber;
    String accountHolderName;
    double balance;

    BankAccount(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited Amount: " + amount);
    }

    void withdraw(double amount) {
        if (balance >= amount) {
            balance = balance - amount;
            System.out.println("Withdrawn Amount: " + amount);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Current Balance: " + balance);
    }
}
class Account{
    
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(101, "Komala", 5000);
        BankAccount b2 = new BankAccount(102, "Ravi", 3000);

        System.out.println("Account 1 Details");
        b1.deposit(2000);
        b1.withdraw(1000);
        b1.displayBalance();

        System.out.println();

        System.out.println("Account 2 Details");
        b2.deposit(1000);
        b2.withdraw(5000);
        b2.displayBalance();
    }
}
