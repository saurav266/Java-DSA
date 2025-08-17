
import java.util.Arrays;

public class passingarray{
    public static void main(String[] args) {
        int[] arr={2,3,45,6,78};
        for(int ele:arr){
            System.out.print(ele+ " ");
        }
        // int[] num=arr ;// shallow copy
        System.out.println(" ");
        // deap copy
        int[] brr=Arrays.copyOf(arr, arr.length) ;
        for(int ele:brr){
            System.out.print(ele+ " ");
        }
        // also deap compy
        int[] crr=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            crr[i]=arr[i];
        }
    }
    
    // public  static void change(int[] x) {
    //    x[0]=90;
    // }
}