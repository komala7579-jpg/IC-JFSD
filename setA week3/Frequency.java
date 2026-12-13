
public class Frequency{
    public static void main(String[] args){
        String s="banana";
        int n=s.length();
        boolean visited[]=new boolean[n];

        for(int i=0;i<n;i++){
            if(visited[i]){
                continue;
            }

            int count=1;

            for(int j=i+1;j<n;j++){
                if(s.charAt(i)==s.charAt(j)){
                    count++;
                    visited[j]=true;
                }
            }

            System.out.println(s.charAt(i)+" = "+count);
        }
    }
}
