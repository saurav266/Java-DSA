
import java.util.Scanner;

public class power{
    public static int po(int a,int b){
       
        if(b==0){
            
            return 1 ;
        }
        return a* po(a,b-1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter baes");
        int a=sc.nextInt();
        System.out.println("Enter power");
        int b=sc.nextInt();
        System.out.println(po(a,b));
    }
}