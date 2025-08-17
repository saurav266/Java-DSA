import java.util.Scanner;
public  class starcross{
     static void pat(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(i==j || i+j==n+1) System.err.print("*"+" ");
                else System.err.print(" " + " ");
            }
             System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc= new  Scanner(System.in);
        int n=sc.nextInt();
        pat(n);
    }
}