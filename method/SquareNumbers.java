public class SquareNumbers {
    public static void printSquares(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.println(i * i);
        }
    }
    public static void main(String[] args) {
        int n = 5; // or any other number you'd like
        printSquares(n);
    }
}
