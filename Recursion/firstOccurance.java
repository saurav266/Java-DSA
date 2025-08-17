public class firstOccurance{
    
    public static int first(int[] arr,int t,int i){
        if(arr[i]==t) return i;
        if(i==arr.length-1) return -1;
        return first(arr, t, i+1);
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int target = 5;
        System.out.println(first(arr, target, 0));
    }
}