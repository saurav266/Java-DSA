public class rateMazeOptimized{
    public static void print(int sr, int sc, int er, int ec, String ans,int[][] maze){
        if(sr<0 || sc<0) return; 
        if(sr>er || sc>ec) return;
        if(sr==er && sc==ec){
            System.out.println(ans);
            return;
        }
       if(maze[sr][sc]==0) return;
       if(maze[sr][sc]==-1 ) return;
       maze[sr][sc]=-1;
        //go down
        print(sr+1, sc, er, ec, ans+"D",maze);
        //go right
        print(sr, sc+1, er, ec, ans+"R",maze);
       
        // go left
        print(sr, sc-1, er, ec, ans+"L",maze);
        // go up
        print(sr-1, sc, er, ec, ans+"U",maze);
        // backtracking 
        maze[sr][sc]=1;
    }
    public static void main(String[] args) {
        int row=4;
        int col=6;
        // int count=maze(1,1,row,col);
        // System.out.println(count);
        int[][] maze= {{1,0,1,1,1,1},
                       {1,1,1,1,0, 1,},
                       {0,1,1,1,1,1},
                       {0,0,1,0,1,1}};
        print(0,0,row-1,col-1,"",maze);
    }
}