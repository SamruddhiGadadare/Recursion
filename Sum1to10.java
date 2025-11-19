public class Sum1to10 {

    public static int isSum(int n){
        if(n==0){
            return 0;
        }
        return n+isSum(n-1);

    }
    public static void main(String args[]){
        System.out.println(isSum(10));

    }
    
}
