import java.util.Scanner;
public class maxinarray{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int mx=Integer.MIN_VALUE;
        int[][] arr=new int[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                mx=Math.max(mx,arr[i][j]);
            }
        }
        System.out.println(mx);
    }
}