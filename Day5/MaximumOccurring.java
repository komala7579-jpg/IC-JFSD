
import java.util.*;

public class MaximumOccurring{
    public static void main(String[] args){
        int arr[]={4,2,4,3,2,4,2};

        Arrays.sort(arr);

        int max=0;
        int ans=arr[0];

        for(int i=0;i<arr.length;i++){
            int count=0;

            for(int j=0;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }

            if(count>max){
                max=count;
                ans=arr[i];
            }
        }

        System.out.println(ans);
    }
}
