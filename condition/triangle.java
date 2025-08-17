import java.util.Scanner;

public class triangle{
    public static void main(String[] args) {
        Scanner sc=new  Scanner(System.in);
        System.out.println("enter first side");
        int a=sc.nextInt();
        System.out.println("enter second side");
        int b=sc.nextInt();
        System.out.println("enter third side");
        int c=sc.nextInt();
        if(a+b>c && a+c>b && c+b >a){
            System.out.println("valid triangle");
        }
    }
}