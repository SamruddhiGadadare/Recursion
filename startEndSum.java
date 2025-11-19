public class startEndSum {

    public static int sum(int s,int e){
        if(s>e){
            return 0;
        }
        return s+sum(s+1,e);
    }

    public static void main(String args[]){
         System.out.println(sum(1,3));
       
       
    }
    
}
