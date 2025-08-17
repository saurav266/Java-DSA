import java.util.Scanner;
public class square{
    public static void sq(int n){
        int s=n*n;
        System.out.println(s);
    }
    public static void countdigit(int n){
        int count=0;
        while(n>0){
             n=n/10;
            count++;
        }
        System.out.println(count);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        countdigit(n);
        sq(n);
    }
}