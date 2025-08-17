
import java.util.ArrayList;
import java.util.List;
public class perutation{
    public static void print(String str, String ans,List<String> l){
        if(str.length()==0){
            l.add(ans);
            return;
        }
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            String left=str.substring(0,i);   
            String right=str.substring(i+1);
            String res=left+right;
            print(res,ans+ch,l);
        }
    }
    public static void main(String[] args) {
        String str="abc";
        List<String> l=new ArrayList<>();
        print(str,"",l);
        for(int i=0;i<l.size();i++){
            System.out.println(l.get(i));
        }
    }
}