

public class arrayEmplymention{
    public static  class Stack{
       private  int[] arr=new int[5];
       private  int idx=0;
        void push(int x){
            if(isfull()){
                System.out.println("stack is full");
                return;
            }
            arr[idx]=x;
            idx++;
        }
        int peek(){
            if(idx==0){
                System.out.println("The Stack is empty");
                return -1;
            }
            return arr[idx-1];
        }
        void display(){
            for(int i=0;i<idx;i++){
                System.out.print(arr[i]+" ");
            }
        }
        boolean isEmpty(){
            if(idx==0) return true;
            else return false;
        }
        boolean isfull(){
            if(arr.length==idx) return true;
            else return false;
        }
    }
    public static void main(String[] args) {
        Stack st=new Stack();
        st.push(23);
        st.push(34);
        st.push(56);
       // st.pop();
       st.display();

    }
}