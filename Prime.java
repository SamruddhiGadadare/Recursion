
import java.util.Scanner;
public class Prime{
public static Scanner sc=new Scanner(System.in);
public static void main(String args[]){
System.out.println("Enter the start");
int s=sc.nextInt();
System.out.println("enter the n");
int n=sc.nextInt();
boolean flag=true;
System.out.println(isPrime(s,n,flag));



}


public static boolean isPrime(int s, int n, boolean flag){

if(n==s){
return flag;

}if(n%s==0 ||n==1){
return false;
}
else{
flag=true;
}
return  isPrime(s+1, n, flag);
}
}