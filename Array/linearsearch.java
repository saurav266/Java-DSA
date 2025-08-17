import java.util.Scanner;
public class linearsearch{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("eneter array size");
        int n=sc.nextInt();

        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter a number which you want to search");
        int m=sc.nextInt();
        boolean flag=false;
        for(int i=0;i<n;i++){
            if(arr[i]==m){
                flag=true;
            }
        }
        if(flag==true){
            System.out.println("number found");
        }
        else{
            System.out.println("number not found");
        }
    }
}