import java.util.Scanner;

public class Percentage {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the marks of java");
        int java=sc.nextInt();
        System.out.println("enter the marks of English");
        int Eng=sc.nextInt();
        System.out.println("Enter the marks of C");
        int c=sc.nextInt();
        System.out.println("enter the marks of Python");
        int python=sc.nextInt();
        System.out.println("Enter the marks of Kannada");
        int Kannada=sc.nextInt();
        int per=((java+Eng+c+python+Kannada)/500)*100;
        System.out.println("percentage of 5subjects:"+per);
        
    }
    
}
