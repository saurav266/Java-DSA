public class LinkedList{
    class Queue{
        int f;
        int r;
        int[] arr=new int[5];
        Queue(){
            f=-1;
            r=-1;
        }
        void  push(int x){
            if(r==arr.length-1){
                System.out.println("Queue is full");
            } else {
                if(f==-1 && r==-1){
                    f=0;
                    r=0;
                } else {
                    r++;
                }
                arr[r]=x;
            }
        }
        void pop(){
            if(f==-1 && r==-1){
                System.out.println("Queue is empty"); 
            }
            else{

            }
            
        }
    }
    public static void main(String[] args) {
        
    }
}