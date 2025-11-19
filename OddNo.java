public class OddNo {

    public static void isOdd(int n){
        if(n==0){
            return;
        }
       
        isOdd(n-1);

         if(n%2!=0){
        System.out.print(" "+n);
        }
    }
    public static void main(String args[]){
        isOdd(10);

    }
    
}
