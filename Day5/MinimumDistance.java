
public class MinimumDistance{
    public static void main(String[] args){
        int arr[]={3,5,4,2,6,5,6,6,5,4,8};
        int x=5;
        int y=6;

        int min=arr.length;

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(arr[i]==x && arr[j]==y){
                    int diff=i-j;

                    if(diff<0){
                        diff=-diff;
                    }

                    if(diff<min){
                        min=diff;
                    }
                }
            }
        }

        System.out.println(min);
    }
}
