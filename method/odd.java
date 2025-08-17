import java.util.Scanner;
public class odd{
    public static void printodd(int a,int b){
        for(int i=a;i<=b;i++){
            if(i%2!=0){
                System.out.println(i);
            }
        }
    }
    public  static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter first number");
        int a=sc.nextInt();

        System.out.println("enter second number");
        int b=sc.nextInt();

        printodd(a,b);

    }
}