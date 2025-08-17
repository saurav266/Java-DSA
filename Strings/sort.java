
import java.util.Arrays;

public class sort{
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder("saurav");
        // stringbulider ko string mai change karo phir string ko charecter mai 
        String s=sb.toString();
        char[] ch=s.toCharArray();
        Arrays.sort(ch);
        System.out.println(ch);
    }
}