
import java.util.LinkedList;
import java.util.Queue;

public class even{
    public static void main(String[] args) {
        Queue<Integer> q= new LinkedList<>();
        for(int i=1;i<=7;i++){
            q.add(i*10);
        }
        Queue<Integer> evenQueue = new LinkedList<>();
        int n=0;
        while(!q.isEmpty()) {
            
            if(n % 2 == 0) {
                evenQueue.add(q.poll());
                n++;
            }
            else{
                q.poll();
                n++;     
            }
        }
        // Print the even numbers
        System.out.println("Even numbers in the queue:");
        for(int evenNum : evenQueue) {
            System.out.println(evenNum);
        }
    }
}