import java.util.Scanner;
public class Neon {

    public static boolean isNeon(int sqr, int sum,int temp){
       
        if(sqr==0){
            return sum==temp;
        }
        sum=sum+sqr%10;
        return isNeon(sqr/10,sum,temp);

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        // int temp=n;
        int sqr=n*n;
        System.out.println(isNeon(sqr,0,n));


    }
    
}
