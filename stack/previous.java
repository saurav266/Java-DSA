
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
 
public  class previous{
    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 10, 8};
        ArrayList<Integer> result = new ArrayList<>();
        Stack<Integer> st = new Stack<>();
        
        for(int i = 0; i < arr.length; i++) {
          while(!st.isEmpty() && st.peek() >= arr[i]) {
                st.pop();
            }
            if(st.isEmpty()) {
                result.add(-1); // If no smaller element found, add -1
            } else {
                result.add(st.peek()); // Add the previous smaller element
            }
            st.push(arr[i]); // Push the current element onto the stack
        
           System.out.println("Previous Smaller Element: " + result);
        }
    }
}