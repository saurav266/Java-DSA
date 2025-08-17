public class varargs{
    static int sum(int ...arr){
        int res=0;
        for(int a:arr){
            res +=a;
        }
        return res;

    }
    public static void main(String[] args) {
        System.out.println("sum" +sum());

    }
}