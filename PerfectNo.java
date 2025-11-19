public class PerfectNo {

    public static boolean isPerfect(int s, int n,int sum){
        if(n==s){
            return sum==s;
        }
       
        if(n%s==0){
            sum=sum+s;
            
        }
        return isPerfect(s+1, n, sum);
    }
    public static void main(String args[]){
        System.out.println(isPerfect(1,6,0));

    }
    
}
