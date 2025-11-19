public class FactorialNo {

    public static int  isFactorial(int n){
        if(n==0){
            return 1;
        }
        return n*isFactorial(n-1);

    }

    public static void main(String args[]){
        System.out.println(isFactorial(4));
    }
    
}
