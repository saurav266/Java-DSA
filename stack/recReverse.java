
import java.util.Stack;

public class recReverse{
    public static void display(Stack<Integer> st){
        if(st.isEmpty()){
            return;
        }
        int x= st.pop();
       
        display(st);
        System.out.println(x);
       st.push(x);
    }
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        display(st);
    }
}