package Oops.Abstraction;

public class Main {
    public static void main(String[] args) {

//        Parent ob2=new Parent();
        Son ob = new Son(21);

        ob.career("Engineering");
        ob.partner("curly",26);

        daughter ob1=new daughter(19);
        ob1.career("Doctor");

//        Parent mom =new Parent();
//        WE cannot create an object for abstract constructors

        }
    }
