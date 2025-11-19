public class AutomorphicNo {

    public static void main(String args[]){
        int n = 625;
        int sqr = n * n;

        System.out.println(isAutomorphic(n, sqr));  
    }

    public static boolean isAutomorphic(int n, int sqr){
        
        if(n == 0){
            return true;  
        }

        if(n % 10 != sqr % 10){
            return false;  
        }

        return isAutomorphic(n / 10, sqr / 10);  
    }
}
