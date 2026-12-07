import java.util.Scanner;
class VehiInsu{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter vehicle type (Bike/Car/Truck): ");
        String type=sc.next();
        System.out.print("Enter vehicle age: ");
        int age=sc.nextInt();
        System.out.print("Enter engine capacity: ");
        int cc=sc.nextInt();
        double premium=0;
        if(type.equalsIgnoreCase("Bike")){
            premium=2000;
        }
        else if(type.equalsIgnoreCase("Car")){
            premium=5000;
        }
        else if(type.equalsIgnoreCase("Truck")){
            premium=10000;
        }
        else{
            System.out.println("Invalid vehicle type");
        }
        if(premium>0 && age>=0 && cc>0){
            if(age>5){
                premium=premium+premium*20/100;
            }
            if(cc>1500){
                premium=premium+premium*10/100;
            }
            System.out.println("Insurance Premium: "+premium);
        }
        else{
            System.out.println("Invalid input");
        }
    }
}