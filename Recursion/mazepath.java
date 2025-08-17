
import java.util.Scanner;

public class mazepath{
    public static int maze(int r,int c,int m,int n){
        if(r==m || c==n) return 1;
        int rightways=maze(r ,c+1,m,n);
        int downways=maze(r+1 ,c,m,n);
        return rightways+downways;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.err.println("Enter m");
        int m=sc.nextInt();
        System.out.println("Eneter n");
        int n=sc.nextInt();
        System.out.println(maze(1,1,m,n));
    }
}