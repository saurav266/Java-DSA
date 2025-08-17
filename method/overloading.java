public class overloading{
    static void foo(){
        System.err.println("good morning : ");
    }
    static void foo(int a){
        System.err.println("good morning"+ a + "bro");
    }
    public static void main(String[] args) {
        foo();
        foo(5);
    }
}