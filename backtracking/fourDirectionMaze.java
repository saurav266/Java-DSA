public class fourDirectionMaze{
    public static void print(int sr, int sc, int er, int ec, String ans,boolean[][] isvisited){
        if(sr<0 || sc<0) return;
        if(sr>er || sc>ec) return;
        if(isvisited[sr][sc]==true) return;// v imp
      
        if(sr==er && sc==ec){
            System.out.println(ans);
            return;
        }
        isvisited[sr][sc]=true; 
        //go down
        print(sr+1, sc, er, ec, ans+"D",isvisited);
        //go right
        print(sr, sc+1, er, ec, ans+"R",isvisited);
        // go left
        print(sr, sc-1, er, ec, ans+"L",isvisited);
        // go up
        print(sr-1, sc, er, ec, ans+"U",isvisited);
        isvisited[sr][sc]=false; 
    }
    public static void main(String[] args) { 
        int row=3;
        int col=3;
        // int count=maze(1,1,row,col);
        // System.out.println(count);
        boolean[][] isvisited=new boolean[row][col];
        print(0,0,row-1,col-1,"",isvisited);
    }
}