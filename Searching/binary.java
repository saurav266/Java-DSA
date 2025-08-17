
import java.util.Scanner;

public class binary{
    public static void main(String[] args) {
        int[] arr={1,2,3,4,6,7,8};
        int n=arr.length;
        int lo=0;
        int hi=n-1;
        Scanner sc=new Scanner(System.in);
        int target=sc.nextInt();
        while(lo<=hi){
            int mid=(lo+hi)/2;
            if(arr[mid]==target){
                System.out.println("elemint is found");
                break;
            }
            else if(arr[mid]<target) lo=mid+1;
            else hi=mid-1;
        }

    }
}