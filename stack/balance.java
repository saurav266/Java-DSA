
import java.util.Stack;

public class balance{
    public static void main(String[] args) {
        String str = "({[]}";
        System.out.println(isBalanced(str) ? "Balanced" : "Not Balanced");
    }
    public static boolean isBalanced(String str) {
        Stack<Character> stack = new Stack<>();
        for(char ch: str.toCharArray()){
            if(ch=='(' || ch=='{' || ch=='['){
                stack.push(ch);
            }
            else if(ch==')'){
                if(stack.isEmpty() || stack.peek() != '(') {
                    return false; // Unmatched closing parenthesis
                }
                stack.pop();
            }
            else if(ch=='}'){
                if(stack.isEmpty() || stack.peek() != '{') {
                    return false; // Unmatched closing brace
                }
                stack.pop();
            }
            else if(ch==']'){
                if(stack.isEmpty() || stack.peek() != '[') {
                    return false; // Unmatched closing bracket
                }
                stack.pop();
            }
            
        }
        return stack.isEmpty(); // If stack is empty, all brackets were matched
    }
        
    

}