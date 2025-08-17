
import java.util.HashMap;

public class map{
    public static void main(String[] args) {
        // HashMap<Integer, String> map = new HashMap<>();
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "A");
        map.put(2, "B");
        map.put(3, "C");
        map.put(4, "D");
        map.put(5, "E");
        System.out.println("Size of map: "+map.size());
        for(Integer i: map.keySet()){
            System.out.println("Key: "+i+" Value: "+map.get(i));
        }
        System.err.println(map.get(3));
        for(String val:map.values()){
            System.err.println(val);;
        }
        // Removed erroneous for-each loop
        
    }
}