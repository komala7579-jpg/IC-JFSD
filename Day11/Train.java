import java.util.Scanner;
class Train{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter passenger age: ");
        int age=sc.nextInt();
        System.out.print("Enter distance: ");
        double distance=sc.nextDouble();
        System.out.print("Enter class (Sleeper/AC/General): ");
        String type=sc.next();
        double rate=0,fare;
        if(type.equalsIgnoreCase("Sleeper")){
            rate=1;
        }
        else if(type.equalsIgnoreCase("AC")){
            rate=2;
        }
        else if(type.equalsIgnoreCase("General")){
            rate=0.5;
        }
        else{
            System.out.println("Invalid class");
            return;
        }
        fare=distance*rate;
        if(age<0 || distance<=0){
            System.out.println("Invalid input");
        }
        else if(age<5){
            fare=0;
            System.out.println("Ticket Fare: "+fare);
        }
        else{
            if(age>=60){
                fare=fare*50/100;
            }
            System.out.println("Ticket Fare: "+fare);
        }
    }
}