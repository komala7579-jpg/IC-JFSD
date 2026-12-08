public class Duplicate {
    public static void main(String[] args){
        int a[]={1,2,3,2,1};
        int found=0;

        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
                if(a[i]==a[j]){
                    found=1;
                }
            }
        }
if(found==1){
    System.out.println("Duplicate");
    }else{
        System.out.println("Non Duplicate");
    }
}

}
