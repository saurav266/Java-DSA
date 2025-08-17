public class getor{
    public static void main(String[] args) {
        // Creating an object of the Pen class
        Pen P1= new Pen();
        P1.setColor("Blue");
        P1.setTip(5);
        System.out.println(P1.color);

        
    }
    
}


class Pen{
    String color;
    int tip;

    void setColor(String newColor){
        color=newColor;

    }

    void setTip(int newTip){
        tip= newTip;
    }

}
