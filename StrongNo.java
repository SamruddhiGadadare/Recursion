public class StrongNo {

   public static int  isFactorial(int n){
        if(n==0||n==1){
            return 1;
        }
        return n*isFactorial(n-1);

    }

    public static boolean isStrong(int n, int sum, int temp){
        if(n == 0){
            return sum==temp;             
        }
        int digit = n % 10;
        int fact = isFactorial(digit);
        sum=sum+fact;
        return isStrong(n / 10, sum, temp);   
    }
    
    public static void main(String args[]){
        int n=145;
        int temp=n;
        System.out.println(isStrong(n, 0,temp));

    }
    
}
