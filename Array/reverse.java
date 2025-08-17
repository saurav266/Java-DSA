

public class reverse{
    public static void main(String[] args) {
        int[] arr={3,4,2,5,76,89};
        int n=arr.length;
        for(int ele:arr){
            System.out.print(ele +" ");
        }
        
        System.out.println();
       int i=0;
       int j=n-1;
       while(i<j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        i++;
        j--;
       }
       for(int ele:arr){
        System.out.print(ele +" ");
    }
    }
}