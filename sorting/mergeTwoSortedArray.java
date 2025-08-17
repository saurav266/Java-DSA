public class mergeTwoSortedArray{
    public static void main(String[] args) {
        int[] arr1={1,3,5,7,9};
        int[] arr2={2,4,6,8,10,12};
        int m=arr1.length;
        int n=arr2.length;
        int[] arr=new int[n+m];
        int i=0;
        int j=0;
        int k=0;
        while(i<m && j<n){
            if(arr[i]<=arr2[j]){
                arr[k]=arr1[i];
                i++;
                k++;
            }
            else{
                arr[k]=arr2[j];
                j++;
                k++;
            }
        }
        if(i==m){
            while(j<n){
                arr[k]=arr2[j];
                j++;
                k++;
            }
        }
        if(j==n){
            while(i<m){
                arr[k]=arr1[i];
                i++;
                k++;
            }
        }
         for(int z=0;z<arr.length;z++){
            System.out.print(arr[z] + " ");
         }
    }
}