import java.util.Scanner;
class EmployeeRating{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter employee performance score: ");
        int score=sc.nextInt();
        if(score<0 || score>100){
            System.out.println("Invalid score");
        }
        else if(score>=90){
            System.out.println("Rating: Excellent");
        }
        else if(score>=75){
            System.out.println("Rating: Good");
        }
        else if(score>=50){
            System.out.println("Rating: Average");
        }
        else{
            System.out.println("Rating: Needs Improvement");
        }
    }
}