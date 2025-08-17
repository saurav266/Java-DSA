// Online Java Compiler
// Use this editor to write, compile and run your Java code online

public class seconMerge{
    public static void merge(int[] arr, int si,int mid, int ei){
        int[] temp = new int[ei-si+1];
        
        int i=si;
        int k= 0;
        int j=mid+1;
        
        while(i<=mid && j<=ei){
            if(arr[i]<arr[j]){
                arr[k]=arr[i];
                i++;
                k++;
            }
            else{
                arr[k]= arr[j];
                j++;
                k++;
            }
        }
        while(i<=mid){
            arr[k]=arr[i];
            i++;
            k++;
        }
        while(j<=ei){
            arr[k]=arr[j];
            j++;
            k++;
        }
        // we need to copy of this array into orignal array;
        
        for( k=0,i=si; k<temp.length; k++,i++){
            arr[i]= arr[k];
        }
    }
    public static void mergeSort(int[] arr, int si,int ei){
        if(si>=ei) return;
        int mid= (si+ei)/2;
        mergeSort(arr,si,mid);
        mergeSort(arr,mid+1,ei);
        
        merge(arr,si,mid,ei);
    }
    public static void main(String[] args) {
        int[] arr={2,3,1,5,8,6,4};
        mergeSort(arr,0, arr.length-1);
       for(int i=0;i<arr.length;i++){
           System.out.print(arr[i]);
       }
        
    }
}