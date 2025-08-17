public class rateinDeadMazeFourDir{
    public static void print(int sr, int sc, int er, int ec, String ans,int[][] maze,boolean[][] isvisited){
        if(sr<0 || sc<0) return;
        if(sr>er || sc>ec) return;
        if(sr==er && sc==ec){
            System.out.println(ans);
            return;
        }
       if(maze[sr][sc]==0) return;
       if(isvisited[sr][sc]==true) return;
       isvisited[sr][sc]=true;
        //go down
        print(sr+1, sc, er, ec, ans+"D",maze,isvisited);
        //go right
        print(sr, sc+1, er, ec, ans+"R",maze,isvisited);
        // go left
        print(sr, sc-1, er, ec, ans+"L",maze,isvisited);
        // go up
        print(sr-1, sc, er, ec, ans+"U",maze,isvisited);
        // backtraking
        isvisited[sr][sc]=false;
    }
    public static void main(String[] args) {
        int row=4;
        int col=6;
       
        // System.out.println(count);
        boolean[][] isvisited=new boolean[row][col];
        int[][] maze= {{1,0,1,1,1,1},
                       {1,1,1,1,0, 1,},
                       {0,1,1,1,1,1},
                       {0,0,1,0,1,1}};

        print(0,0,row-1,col-1,"",maze,isvisited);
    }
}