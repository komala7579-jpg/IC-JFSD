public class Num {
     public static void main(String[] args){
        int a[]={10,20,35,40,50};
        int even=0;
        int odd=0;
        for(int i=0;i<a.length;i++){
            if(a[i]%2==0){
                even++;

            }else{
                odd++;
            }
        }
System.out.println("even no: "+even);
System.out.println("odd no :"+odd);
}
}