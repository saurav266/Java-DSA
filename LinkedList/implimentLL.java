
class SLL{
    Node head;
    Node tail;
    int size;// defoult value 0
    void insertAtEnd(int val){
        Node temp=new Node(val);
        if(head==null){
            head=temp;
            tail=temp;
        }
        else{
            tail.next=temp;
            tail=temp;
        }
        size++;
    }
    void insertAthead(int val){
        Node temp=new Node(val);
        if(head==null){
            head=temp;
            tail=temp;
        } 
        else{
            temp.next=head;
            head=temp;
        }
        size++;
    }
    void insert(int idx,int val){
        Node temp=new Node(val);
        if(idx==0) insertAthead(val);
        if(idx==size) insertAtEnd(val);
        Node k=head;
        for(int i=1;i<idx;i++){
            k=k.next;
        }
        temp.next=k.next;
        k.next=temp;
        size++;
    }
    void display(){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.val);
            temp=temp.next;
        }
    }
};
public class implimentLL{
   
    public static void main(String[] args) {
        SLL list= new SLL();
        list.insertAtEnd(50);
        list.insertAtEnd(40);
        list.insertAtEnd(30);
       // list.display();
       // System.out.println(list.size);
        list.insertAthead(70);
       // list.display();
        list.insert(2, 100);
        list.display();
    }
}