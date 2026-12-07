import java.util.Scanner;
class DC{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter order amount: ");
        double amount=sc.nextDouble();
        System.out.print("Enter delivery distance: ");
        double distance=sc.nextDouble();
        System.out.print("Are you a member? (yes/no): ");
        String member=sc.next();
        double charge;
        if(amount<0 || distance<0){
            System.out.println("Invalid input");
        }
        else if(amount>=500){
            charge=0;
            System.out.println("Delivery Charge: "+charge);
        }
        else{
            if(distance<=5){
                charge=30;
            }
            else{
                charge=50;
            }
            if(member.equalsIgnoreCase("yes")){
                charge=charge-20;
            }
            System.out.println("Delivery Charge: "+charge);
        }
    }
}