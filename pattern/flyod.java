import java.util.Scanner;
public  class flyod{
    public static void pat(int n){
        int a=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print(a+" ");
                a++;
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