import java.util.Scanner;
public  class star{
    public static void pat(int n){
        int mid=(n/2)+1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(i==mid || j== mid) System.out.print("*"+ " ");
                else System.err.print(" "+" ");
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