
import java.util.Comparator;
import java.util.PriorityQueue;

public class basicheap{
    public static void main(String[] args) {
        PriorityQueue<Integer> p=new PriorityQueue<>(Comparator.reverseOrder());
        p.add(2);
        p.add(3);
        p.add(8);
        p.add(4);
        p.add(0);
        p.add(5);
        System.out.println(p);
        System.out.println(p.peek());
    }
}