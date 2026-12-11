
import java.util.*;

public class MaxMin{
    public static void main(String[] args){
        int arr[]={1,2,3,4,5,6};
        int temp[]=new int[arr.length];

        int left=0;
        int right=arr.length-1;

        for(int i=0;i<arr.length;i++){
            if(i%2==0){
                temp[i]=arr[right];
                right--;
            }
            else{
                temp[i]=arr[left];
                left++;
            }
        }

        System.out.println(Arrays.toString(temp));
    }
}
