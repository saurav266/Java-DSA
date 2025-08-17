


public class Doubly{
    public static class Node{
        int val;
        Node next;
        Node prev;
        Node(int val){
            this.val=val;
            this.next=null;
            this.prev=null;
        }
    }
    public static void print(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public static void print2(Node tail){
        Node temp=tail;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.prev;
        }
        System.out.println();
    }
    public static void print3(Node random){// you willbe gien any node
        Node temp=random;
        // move the temp backwar to the head;
        while(temp.prev!=null){
            temp=temp.prev;
        }
        // temp is on head;

        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    // insert at head
    public static Node insertAtHead(Node head,int val){
        Node temp=new Node(val);
        temp.next=head;
        head.prev=temp;
        head=temp;
        return head;
    }
    // insert at tail
    public static Node InsertAtTail(Node tail,int val){
        Node temp= new Node(val);
        tail.next=temp;
        temp.prev=tail;
        tail=temp;
        return tail;
    }
    public static void main(String[] args) {
        Node a= new Node(4);
        Node b= new Node(5);
        Node c= new Node(6);
        Node d= new Node(7);
        Node e= new Node(8);
        a.prev=null;
        a.next=b;
        b.prev=a;
        b.next=c;
        c.prev=b;
        c.next=d;
        d.prev=c;
        d.next=e;
        e.prev=d;
        print(a);
        print2(e);
        print3(c); // c is the random node
        a=insertAtHead(a,3);
        print(a);
        e=InsertAtTail(e,9);
        print2(e);

    }
}