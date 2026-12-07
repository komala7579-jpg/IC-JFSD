public class ATM {
    private int accountNumber;
    private int pin;
    private double availableBalance;

    public ATM(int accountNumber, int pin, double availableBalance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.availableBalance = availableBalance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getAvailableBalance() {
        return availableBalance;
    }

    public void setPin(int pin) {
        if (pin >= 1000 && pin <= 9999) {
            this.pin = pin;
            System.out.println("PIN updated successfully");
        }
        else {
            System.out.println("Invalid PIN");
        }
    }

    public boolean verifyPin(int enteredPin) {
        if (this.pin == enteredPin) {
            return true;
        }
        return false;
    }

    public void withdraw(int enteredPin, double amount) {
        if (verifyPin(enteredPin)) {
            if (amount > 0 && amount <= availableBalance) {
                availableBalance = availableBalance - amount;
                System.out.println("Withdrawal Successful");
                System.out.println("Withdrawn Amount: " + amount);
                System.out.println("Remaining Balance: " + availableBalance);
            }
            else {
                System.out.println("Invalid Amount or Insufficient Balance");
            }
        }
        else {
            System.out.println("Incorrect PIN");
        }
    }

    public void balanceEnquiry(int enteredPin) {
        if (verifyPin(enteredPin)) {
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Available Balance: " + availableBalance);
        }
        else {
            System.out.println("Incorrect PIN");
        }
    }

    public static void main(String[] args) {
        ATM a1 = new ATM(123456, 1234, 10000);
        a1.balanceEnquiry(1234);
        a1.withdraw(1234, 2000);
        a1.withdraw(1111, 1000);
        a1.withdraw(1234, 15000);
        a1.balanceEnquiry(1234);
    }
}