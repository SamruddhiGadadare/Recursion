public class Amstrong {
    

    public static boolean isAmstrong(int n, int sum,int temp){
        
        if(temp==0){
            return n==sum ;
        }
        int rem=temp%10;
        sum=sum+rem*rem*rem;
        return isAmstrong(n,sum,temp/10);
    }
    public static void main(String args[]){
        int n;
        System.out.println(isAmstrong(153,0,153));

    }
    
}
