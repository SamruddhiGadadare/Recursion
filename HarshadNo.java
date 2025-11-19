public class HarshadNo {

    public static boolean isHarshad(int n,int sum,int temp){
        if(n==0){
            return temp%sum==0;
        }
        sum=sum+(n%10);
        return isHarshad(n/10,sum,temp);
    }
    public static void main(String args[]){
        int n=34;
        int temp=n;
        
        System.out.println(isHarshad(n, 0,temp));

    }
    
}
