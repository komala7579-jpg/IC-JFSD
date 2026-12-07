abstract class LeaveManagement{
    abstract void calculateLeaveBalance();
    void displayLeaveDetails(){
        System.out.println("Employee Leave Details");
    }
}
class PermanentEmployee extends LeaveManagement{
    int annualLeave=24;
    int leaveTaken=5;
    void calculateLeaveBalance(){
        int balance=annualLeave-leaveTaken;
        System.out.println("Permanent Employee Leave Balance: "+balance);
    }
}
class ContractEmployee extends LeaveManagement{
    int annualLeave=12;
    int leaveTaken=4;
    void calculateLeaveBalance(){
        int balance=annualLeave-leaveTaken;
        System.out.println("Contract Employee Leave Balance: "+balance);
    }
}
public class Leave{
    public static void main(String[] args){
        LeaveManagement l;
        l=new PermanentEmployee();
        l.displayLeaveDetails();
        l.calculateLeaveBalance();
        l=new ContractEmployee();
        l.displayLeaveDetails();
        l.calculateLeaveBalance();
    }
}