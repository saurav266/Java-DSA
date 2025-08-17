public class mergesort{
    public static void sort(int[] arr1,int[] arr2,int[] arr){
        int m=arr1.length;
        int n=arr2.length;
        int i=0;
        int j=0;
        int k=0;
        while(i<m && j<n){
            if(arr1[i]<=arr2[j]){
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
    }
    public static void merge(int[] arr){
        int n=arr.length;
        // cretae two arrays if n/2 each
        if(n==1) return; 
        int[] a=new int[n/2];
        int[] b=new int[n-n/2];
        for(int i=0;i<n/2;i++){
            a[i]=arr[i];
        }
        for(int i=0;i<n-n/2;i++){
            b[i]=arr[i+n/2];
        }
        merge(a);
        merge(b);
        sort(a, b, arr);
    }
    public static void main(String[] args) {
        int[] arr={5,2,3,1};
       
        merge(arr);
        for(int z=0;z<arr.length;z++){
            System.out.print(arr[z] + " ");
         }
    }
    
}