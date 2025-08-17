
public class mergetow{
    public static void main(String[] args) {
        int[] arr={1,3,5,7,9};
        int[] brr={2,4,6,8,10};
        int n=arr.length;
        int m=brr.length;
        int[] crr=new int[n+m];
        int i=0;
        int j=0;
        int k=0;
        while(i<n && j<m){
            if(arr[i]<=brr[j]){
                crr[k]=arr[i];
                k++;
                i++;
            }
            else{
                crr[k]=brr[j];
                k++;
                j++;
            }
        }
        if(i==n){
            while(j<m){
                crr[k]=brr[j];
                j++;
                k++;
            }
        }
        if(j==n){
            while(i<m){
                crr[k]=arr[i];
                i++;
                k++;
            }
        }
        for(int ele : crr){
            System.out.print(ele +" ");
        }
    }
}