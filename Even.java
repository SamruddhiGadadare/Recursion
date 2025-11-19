public class Even {
    public static void main(String args[]){
      isEven(1,10,12);


    }
    public static void isEven(int s,int e,int n){
        if(n==0){
           return;
            
        }
        isEven(s,e,n-1);
        if(n%2==0){
            System.out.println(n);
        }
    }
    
}
