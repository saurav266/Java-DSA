
import java.util.ArrayList;
import java.util.Stack;

public  class nextGreater{
    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 10, 8};
        ArrayList<Integer> result =new ArrayList<>();
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty() && st.peek()<arr[i]){
                result.add(arr[i]);
                st.pop();
            }
            st.push(arr[i]);
        }
        while(st.size()>0){
            result.add(-1); // If no greater element found, add -1
            st.pop();   
        }
        System.out.println("Next Greater Element: " + result);
    }

}