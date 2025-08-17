public class array{
    public static class queue{
        int f=-1;
        int r=-1;
        int size=0;
        int[] arr=new int[5]; 

        public void add(int v){
            if(arr.length==f){
                System.out.println("arra is full");
                return;
            }
            if(f==-1 && r==-1){
                f=r=0;
                arr[0]=v;
            }
            else {
                arr[r++]=v;
            }
            size++;
        }
        public int remove(){
            // check underflow condition
            if(size==0){
                System.out.println("queue is empty");
                return -1;
            }
            else{
                int val=arr[f];
                f++;
                size--;
                return val;
            }
        }
        public int peek(){
            if(size==0){
                System.out.println("queue is empty");
                return -1;
            }
            else {
                return arr[f];
            }
        }
        public void display(){
            if(size==0){
                System.out.println("queue is empty");
                return;
            }
            else{
                for(int i=f;i<=r;i++){
                    System.out.print(arr[i]+" ");
                }
            }
        }
    }
    public static void main(String[] args) {
        queue q=new queue();
        q.add(2);
        q.add(5);
        q.display();
    }
}