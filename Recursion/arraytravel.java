public class arraytravel{
    private static void print(int i,int[] arr){
        if(i==arr.length) return;
        System.out.print(arr[i] + " ");
        print(i+1, arr);
    }
    public static void main(String[] args) {
        int[] arr={3,2,5,8,5,6,1,9,7};
        print(0,arr);
    }
}