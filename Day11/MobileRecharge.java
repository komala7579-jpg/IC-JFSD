public class MobileRecharge {
    private String mobileNumber;
    private String operator;
    private double rechargeAmount;
    private int validity;

    public MobileRecharge(String mobileNumber, String operator, double rechargeAmount, int validity) {
        this.mobileNumber = mobileNumber;
        this.operator = operator;
        this.rechargeAmount = rechargeAmount;
        this.validity = validity;
    }

    public void recharge(double amount) {
        if (mobileNumber.length() == 10) {
            if (amount > 0) {
                rechargeAmount = amount;
                System.out.println("Recharge Successful");
                System.out.println("Recharge Amount: " + rechargeAmount);
                System.out.println("Validity: " + validity + " Days");
            }
            else {
                System.out.println("Invalid Amount");
            }
        }
        else {
            System.out.println("Invalid Mobile Number");
        }
    }

    public void display() {
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Operator: " + operator);
        System.out.println("Recharge Amount: " + rechargeAmount);
        System.out.println("Validity: " + validity + " Days");
    }

    public static void main(String[] args) {
        MobileRecharge m1 = new MobileRecharge("9876543210", "Jio", 0, 28);

        m1.recharge(299);
        m1.display();
    }
}