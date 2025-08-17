public class removeDuplicate{
    public static void remove(String str,int idx, StringBuilder newstr,boolean[] mp){
        if(idx==str.length()){
            System.out.println(newstr);
            return;
        }
        // kaam
        char curr = str.charAt(idx); 
        if(mp[curr-'a']==true){
            // duplicate
            remove(str, idx+1, newstr, mp); 
        }else{
            // not duplicate
            mp[curr-'a']=true;
            newstr.append(curr);
            remove(str, idx+1, newstr, mp);
        } 
    }
    public static void main(String[] args) {
        String str = "appnnacollege";
        boolean[] mp = new boolean[26];
        StringBuilder newstr = new StringBuilder("");

        remove(str, 0, newstr, mp);
        // System.out.println(newstr);
        // System.out.println(mp);
    }
}