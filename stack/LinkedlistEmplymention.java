public class LinkedlistEmplymention{
    public static  class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
            this.next=null;
        }
    }
    public  static class Stack{
        Node head=null;
        int size=0;

        void push(int x){
            Node temp=new Node(x);
            temp.next=head;
            head=temp;
            size++;
        }
        int size(){
            return size;
        }
        int pop(){
            if(head==null) return -1;
            int x=head.val;
            head=head.next;
            size--;
            return x;
        }
        int peek(){
            if(head==null) return -1;

            int x=head.val;
            return  x;
        }
        void display(){
            displayrec(head);
        }
        void displayrec(Node h){
            if(h== null) return;
            displayrec(h.next);
            System.out.println(h.val);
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