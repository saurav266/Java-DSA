public class clas{
    public static void main(String[] args) {
        // Creating an object of the Pen class
        Pen P1= new Pen();
        P1.setColor("Blue");
        P1.setTip(5);
        System.out.println(P1.color);

        BankAccount myAccount= new BankAccount();
        myAccount.userName="saurav";
        myAccount.setPassword("1234");
        System.out.println(myAccount.userName);
    }
    
}

class BankAccount{
    public  String userName;
    private String password;
    public  void setPassword(String newPassword){
       password=newPassword;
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

class Student{
    String name;
    int age;
    float percentage;

    void calculate(int phy,int math,int chem){
        percentage=(phy+math+chem)/3;
    }
}