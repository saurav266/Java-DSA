
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Stack;

public class revrerse{
    public static void main(String[] args) {
        Queue<Integer> q=new ArrayDeque<>();
       for(int i=5;i>0;i--){
        q.add(i);
       }
       System.out.println(q);
       Stack<Integer> st=new Stack<>();
       while(!q.isEmpty()){
        int x=q.peek();
        q.poll();
        st.push(x);
       }
       while(!st.isEmpty()){
        q.add(st.pop());
       }
       System.out.println(q);
    }
}