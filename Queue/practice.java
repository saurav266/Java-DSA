
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class practice{
    public static void main(String[] arge){
        Queue<Integer> q= new LinkedList<>();
        for(int i=0;i<=5;i++){
            q.add(i);
        }
        Stack<Integer> st = new Stack<>();
        while(!q.isEmpty()){
            int x=q.poll();
            st.push(x);

        }
        while(!st.isEmpty()){
            q.add(st.pop());
        }
        System.out.println("Reversed Queue: " + q);
    }
}