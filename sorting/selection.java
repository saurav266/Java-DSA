public class selection{
    public static void main(String[] args) {
        int[] arr={2,4,7,9,1,6};
        int n=arr.length;
        for(int i=0;i<n;i++){
            int min=Integer.MAX_VALUE;
            int minidx=-1;
            for(int j=i;j<n;j++){
                if(arr[j]<min){
                    min=arr[j];
                    minidx=j;
                }
            }
            //swap arr[i] andarr[minidx]
            int temp=arr[i];
            arr[i]=arr[minidx];
            arr[minidx]=temp;
        }
       for (Object elem : arr) {
           System.out.print(elem + " ");
       }
    }
}