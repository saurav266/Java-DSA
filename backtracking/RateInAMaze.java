public class RateInAMaze{
    public static int maze(int sr, int sc, int er, int ec){
        if(sr==er && sc==ec) return 1;
        if(sr>er || sc>ec) return 0;
        
        int down=maze(sr+1, sc, er, ec);
        int right=maze(sr, sc+1, er, ec);
        int total=down+right;
        return total;                         
       
    }
    public static void print(int sr, int sc, int er, int ec, String ans){
        if(sr==er && sc==ec){
            System.out.println(ans);
            return;
        }
        if(sr>er || sc>ec) return;
        //go down
        print(sr+1, sc, er, ec, ans+"D");
        //go right
        print(sr, sc+1, er, ec, ans+"R");
    }
    public static void main(String[] args) {
        int row=3;
        int col=3;
        // int count=maze(1,1,row,col);
        // System.out.println(count);
        print(1,1,row,col,"");
    }
}