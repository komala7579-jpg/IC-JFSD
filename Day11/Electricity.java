import java.util.Scanner;
class Electricity{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int total=0,highest=0,month=0;
        int units[]=new int[6];
        for(int i=0;i<6;i++){
            System.out.print("Enter month "+(i+1)+" units: ");
            units[i]=sc.nextInt();
            total=total+units[i];
            if(units[i]>highest){
                highest=units[i];
                month=i+1;
            }
        }
        double average=total/6.0;
        System.out.println("Total Consumption: "+total);
        System.out.println("Average Consumption: "+average);
        System.out.println("Highest Consumption: "+highest);
        System.out.println("Highest Consumption Month: "+month);
    }
}