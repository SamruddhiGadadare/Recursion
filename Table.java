public class Table {

    public static void isTable(int n,int i){
        if(i>10){
            return;
        }
           
       
        System.out.print(" "+n*i);
        isTable(n,i+1);
        
     
    }
    


    public static void main(String args[]){
        isTable(2,1);


    }
    
}
