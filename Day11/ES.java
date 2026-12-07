import java.util.Scanner;
class ES{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter monthly salary: ");
        double salary=sc.nextDouble();
        System.out.print("Enter total working days: ");
        int totalDays=sc.nextInt();
        System.out.print("Enter present days: ");
        int presentDays=sc.nextInt();
        if(totalDays>0 && presentDays>=0 && presentDays<=totalDays){
            double perDay=salary/totalDays;
            double payable=perDay*presentDays;
            System.out.println("Payable Salary: "+payable);
        }
        else{
            System.out.println("Invalid attendance");
        }
    }
}