public class maxKnight{
    static int maxknight=-1;
    static  int number=3;
    public static boolean isSafe(char[][] board,int row,int col){
        int n= board.length;
        
        int i,j;
        // 2up 1 right
        i= row-2;
        j=col+1;
        if(i>=0 && j<n && board[i][j]=='K') return false;

        // 2up 1 left
        i= row-2;
        j=col-1;
        if(i>=0 && j>=0  && board[i][j]=='K') return false;

         // 2 down 1 right
        i= row+2;
        j=col+1;
        if(i<n && j<n && board[i][j]=='K') return false;

        // 2 down 1 left
        i= row+2;
        j=col-1;
        if(i<n && j>=0  && board[i][j]=='K') return false;
         // 2 right 1 up
        i= row-1;
        j=col+2;
        if(i>=0 && j<n  && board[i][j]=='K') return false;
          // 2 right 1 down
        i= row+1;
        j=col+2;
        if(i<n && j<n  && board[i][j]=='K') return false;

         // 2 left 1 up
        i= row-1;
        j=col-2;
        if(i>=0 && j>=0  && board[i][j]=='K') return false;
          // 2 right 1 down
        i= row+1;
        j=col-2;
        if(i<n && j>=0  && board[i][j]=='K') return false;
        return true;

    }
    public static  void maxKnightUtil(char[][] board,int row,int col,int count){
        int n= board.length; 
        if(row==n){// base case
        //    if(count==number){
        //     for(int i=0;i<n;i++){
        //         for(int j=0;j<n;j++){
        //             System.out.print(board[i][j]+" ");
        //         }
        //         System.out.println();
        //     }
        //     System.out.println();
        // }
        maxknight=Math.max(maxknight,count);
            return;
        }
        else if(isSafe(board, row, col)){
            board[row][col]='K';
            if(col!=n-1) maxKnightUtil(board, row, col+1, count+1);
            else  maxKnightUtil(board, row+1, 0, count+1);
            board[row][col]='X';
        }
        if(col!=n-1) maxKnightUtil(board, row, col+1, count);
        else  maxKnightUtil(board, row+1, 0, count);
        
    }
   
        public static void main(String[] args) {
        int n=3;
        char[][] board=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='X';
            }
        }
        maxKnightUtil(board,0,0,0);
         System.out.println("Maximum knights that can be placed: " + maxknight);
    }

}