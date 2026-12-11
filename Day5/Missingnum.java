import java.util.*;

public class Missingnum{
    public static void main(String[] args){
        int arr[]={3,4,-1,1};
        int temp[]=arr.clone();

        Arrays.sort(temp);

        int ans=1;

        for(int i=0;i<temp.length;i++){
            if(temp[i]==ans){
                ans++;
            }
        }

        System.out.println(ans);
    }
}