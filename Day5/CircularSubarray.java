
public class CircularSubarray{
    public static void main(String[] args){
        int arr[]={5,-3,5};

        int total=0;
        int maxSum=arr[0];
        int minSum=arr[0];

        int currentMax=0;
        int currentMin=0;

        for(int i=0;i<arr.length;i++){
            total=total+arr[i];

            currentMax=currentMax+arr[i];
            if(currentMax>maxSum){
                maxSum=currentMax;
            }
            if(currentMax<0){
                currentMax=0;
            }

            currentMin=currentMin+arr[i];
            if(currentMin<minSum){
                minSum=currentMin;
            }
            if(currentMin>0){
                currentMin=0;
            }
        }

        int circularSum=total-minSum;

        if(maxSum<0){
            System.out.println(maxSum);
        }
        else if(circularSum>maxSum){
            System.out.println(circularSum);
        }
        else{
            System.out.println(maxSum);
        }
    }
}
