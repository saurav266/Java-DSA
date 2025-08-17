
import java.util.Stack;

public class practice{
    public static void main(String[] args) {
        Stack<Integer> st= new Stack<>();
        st.push(3);
        st.push(2);
        st.push(1);
        st.push(4);
        st.push(5);
        print(st);
        // System.out.println("Stack: " + st);
        // reverseStack(st);
        // System.out.println("Top element: " + st.peek());
        // System.out.println("Stack: " + st);
    }
    public static void print(Stack<Integer> st){
        if(st.isEmpty()){
            System.out.println("Stack is empty");
            return;
        }
        int top= st.peek();
        st.pop();
        
        print(st);
        System.out.print(top);
        st.push(top); // Push the top element back after printing
    }
    public static void reverseStack(Stack<Integer> st){
        if(st.isEmpty()) {
            return;
        }
        Stack<Integer> temp = new Stack<>();
        if(st.size()>0){
            int top=st.peek();
            st.pop();
            temp.push(top);
        }
        System.out.println("Temporary Stack: " + temp);
    }
    
}