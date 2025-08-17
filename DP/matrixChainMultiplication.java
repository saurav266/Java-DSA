public class matrixChainMultiplication{
    public static int mcm(int i, int j, int[] arr){
        if(i==j) return 0;
        int mincost=Integer.MAX_VALUE;
        for(int k=i;k<j;k++){
            int x= arr[i] *arr[k+1] *arr[j+1];
            int totalcost=mcm(i, k, arr) + mcm(k+1, j, arr) +x;
            mincost=Math.min(mincost, totalcost);
        }
        return mincost;
    }
    public static int matrixChain( int i, int j,int[][] arr, int[][] dp){
        if(i==j) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int mincost=Integer.MAX_VALUE;
        for(int k=i;k<j;k++){
            int x= arr[i][0] *arr[k][1] *arr[j][1];
            int totalcost=matrixChain(i, k, arr,dp) + matrixChain(k+1, j, arr,dp) +x;
            mincost=Math.min(mincost, totalcost);
        }
        return dp[i][j]=mincost;
    }
    public static void main(String[] args){
        int[][] arr = {{1, 2}, {2, 3}, {3, 4}};
        int[] arr2={1,2,3,4};
        int n=arr.length;
        int m=arr2.length;
        int[][] dp = new int[n-1][n-1];
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++){
                dp[i][j]=-1;
            }
        }
        System.out.println(mcm(0,m-2,arr2));
        System.out.println(matrixChain(0,n-2,arr,dp));
    }
}