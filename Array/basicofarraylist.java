
import java.util.ArrayList;

public class basicofarraylist{
    public static void main(String[] args) {
       ArrayList<Integer> arr=new ArrayList<>(6);
       arr.add(0, 23);
       arr.add(1, 33);
       arr.add(2, 43);
       arr.add(3, 53);
       arr.add(4, 63);
       arr.add(5, 83);
      // System.out.println(arr.get(3));// arr[3]
       for(int i=0;i<6;i++){
        System.out.print(arr.get(i) +" ");
       }
       System.out.println(arr);

    }
}