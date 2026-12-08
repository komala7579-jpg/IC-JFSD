
public class PrimeOptimized{
    public static void main(String[] args){
        int n=15;
        int count=0;

        if(n<=1){
            System.out.println("Not Prime");
        }
        else{
            for(int i=2;i*i<=n;i++){
                if(n%i==0){
                    count++;
                    break;
                }
            }

            if(count==0){
                System.out.println("Prime Number");
            }
            else{
                System.out.println("Not Prime");
            }
        }
    }
}
