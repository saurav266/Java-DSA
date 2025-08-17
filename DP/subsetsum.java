

public class subsetsum{
    public static boolean subset(int i,int[] arr,int target,int[][] dp){
        if(i<0){
            if(target==0) return true;
            else return false;
        }
       
        if(dp[i][target]!=-1){
            if(dp[i][target]==1) return true;
            else return  false;
        }
        boolean ans= false;
        boolean skip=subset(i-1,  arr, target,dp);
        if(target-arr[i]<0) ans=skip;
        else{
            boolean pick=subset(i-1 ,arr, target-arr[i],dp);
            ans=pick || skip;
        }
       if(ans==true) dp[i][target]=1;
       else dp[i][target]=0;
        return ans; 

    }
    public static void main(String[] args) {
        int[] arr={8,5,2,3};
        int target=9;
        int n=arr.length;
        int[][] dp= new int[arr.length][target+1];
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++){
                dp[i][j]=-1;
            }
        }
        System.out.println(subset(n-1 ,arr,target,dp));
    }
}