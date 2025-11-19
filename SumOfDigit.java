public class SumOfDigit{

public static void main(String args[]){
System.out.println(isSum(153,0));
}

public static int  isSum(int n ,int sum){

if(n==0){
return sum;
}
sum=sum+(n%10);
return isSum(n/10,sum);
}
}