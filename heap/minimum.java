
import java.util.ArrayList;
import java.util.PriorityQueue;

public class minimum{
    public static void main(String[] args) {
        int[] arr={4,2,7,6,9};
       PriorityQueue<Integer> pq= new PriorityQueue<>();
    
    for(int ele :arr){
        pq.add(ele);
    }
    ArrayList<Integer> ans= new ArrayList<>();
    while(pq.size()>1){
        int x=pq.remove();
        int y= pq.remove();
        pq.add(x+y);
        ans.add(x+y);
    }
    int sum=0;
    for(int i=0;i<ans.size();i++){
         sum +=ans.get(i);
    }
    System.out.println(sum);
}
}