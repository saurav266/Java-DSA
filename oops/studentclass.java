public class studentclass{
    
    public static void change(student y){
        y.name="rohan";
    }
    public static void main(String[] args) {
        student x=new student();
        x.name="saurav";
        //x.rno=23;
        change(x);
        System.out.println(x.getrno());
        x.setRon(34);
        System.out.println(x.getrno());
    }
}