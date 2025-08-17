public class tiling{
    public static int tile(int n){
       if(n==0 || n==1) return 1;
    
        //kaam
        // vertical
        return tile(n-1)+tile(n-2);
    }
    public static void main(String[] args) {
        System.err.println(tile(4));
    
    }
}