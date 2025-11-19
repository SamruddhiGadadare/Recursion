public class PalindromNo {

    public static boolean isPalindromNo(int n,int temp,int rev){
        if(n==0){
            return rev==temp;
        }
        int digit=n%10;
        rev=rev*10+digit;
        return isPalindromNo(n/10,temp,rev);
        

    }
    public static void main(String args[]){
        int n=122;
       int temp=n;
        System.out.println(isPalindromNo(n,temp,0));

    }
    
}
