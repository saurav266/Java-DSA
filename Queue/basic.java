
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Stack;

public class basic{
    public static void main(String[] args) {
        Queue<Integer> qu=new ArrayDeque<>();
        Queue<Integer> q=new ArrayDeque<>();
        Stack<Integer> st=new Stack<>();    
        qu.add(1);
        qu.add(2);
        qu.add(4);
         qu.peek();
        System.out.println(qu.poll());
        // qu.poll();
        // System.out.println(qu.peek());
        // System.out.println(qu);
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println("Stack: " + st.peek());
        
    }
}