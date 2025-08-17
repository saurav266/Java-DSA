import java.util.Scanner;
public class basic{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("eneter array size");
        int n=sc.nextInt();

        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i] +" ");
        }
        
    }
}