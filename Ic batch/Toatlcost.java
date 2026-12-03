import java.util.Scanner;

class Totalcost{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Original cost");
        int cost=sc.nextInt();
        System.out.println("enter the profit percentage");
        int profit=sc.nextInt();
        int total=cost+((profit/100)*cost);
        System.out.println("Totalcost:"+total);
    }
}