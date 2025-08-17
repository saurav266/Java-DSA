public class power{
    public static int optimize(int n,int p){
        if(p==0) return 1;
        int halfppwer=optimize(n, p/2);
        halfppwer*=halfppwer;
        if(p%2!=0) halfppwer*=n;
        return halfppwer;
    }
    public static int power(int n,int p){
        if(p==0) return 1;
        return n*power(n, p-1);
    }
    public static void main(String[] args) {
        int n=2; 
        int p=3;
        System.out.println(optimize(n, p));
    }
}