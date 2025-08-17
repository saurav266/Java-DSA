
import java.util.ArrayList;
public class allOcuurance{
    public static int allIndex(int[] arr,int idx,int target,ArrayList<Integer> list){
        if(arr.length==idx){
            System.out.println(""+list);
            return 0;
        }
        if(arr[idx]== target){
            list.add(idx);
        
        }
        return allIndex(arr, idx+1, target, list);
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,2,2,9,10}; 
        int target = 2;
        ArrayList<Integer> list = new ArrayList<>();
        allIndex(arr, 0, target, list);
    }
}