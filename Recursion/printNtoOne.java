
import java.util.Scanner;

public class printNtoOne{
    public static void print(int n){
        if(n==0) return;
        System.err.println(n);
        print(n-1);
    }
    public static void print1(int x,int n){
        if(x>n) return;
        System.out.println(x);
        print1(x+1, n);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        //print(n);
        print1(1,n);
    }
}