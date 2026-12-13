
public class SubarraySum{
    public static void main(String[] args){
        int arr[]={1,2,3,7,5};
        int target=12;

        int left=0;
        int sum=0;
        int flag=0;

        for(int right=0;right<arr.length;right++){
            sum=sum+arr[right];

            while(sum>target){
                sum=sum-arr[left];
                left++;
            }

            if(sum==target){
                for(int i=left;i<=right;i++){
                    System.out.print(arr[i]+" ");
                }
                flag=1;
                break;
            }
        }

        if(flag==0){
            System.out.println("Subarray not found");
        }
    }
}
