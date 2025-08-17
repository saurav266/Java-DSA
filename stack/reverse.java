
import java.util.Stack;

public class reverse{
    
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(23);
        st.push(34);
        st.push(50);
         //System.out.println(st.pop());
        // System.out.println(st.peek())
        //System.out.print(st+ " " );
        Stack<Integer> rev=new Stack<>();
        while(!st.isEmpty()){
            rev.push(st.pop());
        }
        System.out.print(rev+" ");
    }
}