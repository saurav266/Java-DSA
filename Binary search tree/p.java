class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val = val;
        left = right = null;
    }

}
public class p{
    static int n;
    public static void display(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.val + " ");
        display(root.left);
        display(root.right);
    }
    public int size(Node root){
        if(root==null){
            return 0;
        }
        return 1 + size(root.left) + size(root.right);
    }
    public static int level(Node root){
        if(root==null){
            return 0;
        }
        return 1 + Math.max(level(root.left), level(root.right));
    }
   public static void main(String[] args) {
    Node root= new Node(0);
    root.left= new Node(1);
    root.right= new Node(2);
    root.left.left = new Node(4);
    root.left.right = new Node(5);
    root.right.left = new Node(6);
    root.right.right = new Node(7);
    display(root);
    System.out.println("\nSize of the tree: " + new p().size(root));
    System.out.println("Level of the tree: " + level(root));
   }

}