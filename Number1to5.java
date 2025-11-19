public class Number1to5{

public static void isPrint(int n){
if(n==0){
return;
}
isPrint(n-1);
System.out.print(" "+n);


}

public static void main(String args[]){

    isPrint(5);
}
}
