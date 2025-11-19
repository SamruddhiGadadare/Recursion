public class SpyNo {
    public static boolean isSpyNo(int n,int add,int mult){
        if(n==0){
            return add == mult;
        }
         add=add+(n%10);
         mult=mult*(n%10);
        return isSpyNo(n/10,add,mult);

    }
    public static void main(String args[]){
        System.out.println (isSpyNo(1124,0,1));

    }
    
}
