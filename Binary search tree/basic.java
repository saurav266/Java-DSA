
import java.util.*;

class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val = val;
        left = right = null;
    }
};

public class basic{
    static int n;
    public static  void display(Node root){
        if(root==null){
            return;
        }
        System.out.print(root. val+" ");
        display(root.left);
       display(root.right);
    }
    public static int sum(Node root){
        if(root==null){
            return 0;
        }
        int s=0;
        s+=root.val+sum(root.left)+sum(root.right);
        
        
        return s;
    }
    public static int product(Node root){
        if(root==null){
            return 1;
        }
        int p=1;
        p*=root.val*product(root.left)*product(root.right);
        
        return p;
    }
    public static int max(Node root){
        if(root==null){
            return Integer.MIN_VALUE;
        }
       
        return Math.max(root.val,Math.max(max(root.left),max(root.right)));
    }
    public static int size(Node root){
        if(root==null){
            return 0;
        }
        return 1+size(root.left)+size(root.right);
    }
    public static int level(Node root){
        if(root==null){
            return 0;
        }
        return 1+Math.max(level(root.left),level(root.right));
    }
    public static void levelOrder(Node root){
        Queue<Node> q = new LinkedList<>();
        if(root!=null) q.add(root);
        while(!q.isEmpty()){
            Node temp = q.poll();
            System.out.print(temp.val+" ");
            if(temp.left!=null) q.add(temp.left);
            if(temp.right!=null) q.add(temp.right);
        }

    }
    public static void nthorder(Node root,int level){
        if(root==null){
            return;
        }
        if(n==level){
            System.out.print(root.val+" ");
            return;
        }
        nthorder(root.left,level+1);
        nthorder(root.right,level+1);
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        System.out.println(root.val);
        display(root);
        System.out.println(sum(root));
        System.out.println(product(root));
        
       System.out.println( max(root));
       System.out.println(size(root));
       System.out.println("level of tree is "+level(root));
       levelOrder(root);
       Scanner sc= new Scanner(System.in);
        n = sc.nextInt();
       nthorder(root,0);
    }
}