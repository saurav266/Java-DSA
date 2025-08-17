import java.util.Scanner;
public class areaofcircle{
     static double circle(double r){
        return Math.PI*r*r;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter radius");
        double r=sc.nextDouble();

        double area= circle(r);

        System.out.println("area of a circlev : "+area);
    }
}