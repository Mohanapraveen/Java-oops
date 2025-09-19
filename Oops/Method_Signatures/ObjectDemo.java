package Oops.Method_Signatures;


public class ObjectDemo {
    int num;
    public ObjectDemo(int num){
        this.num=num;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
//        return  num;
    }

    @Override
    public boolean equals(Object obj) {
//        return super.equals(obj);
        return this.num == ((ObjectDemo) obj).num;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return super.toString();
    }
    public static void main(String[] args){
        ObjectDemo ob=new ObjectDemo(23);
        ObjectDemo ob1=new ObjectDemo(23);
        ObjectDemo ob2=ob1;

//        System.out.println(ob.hashCode());
//        System.out.println(ob1.hashCode());
//        System.out.println(ob2.hashCode());

//        System.out.println(ob == ob1);//false checks for address
//        System.out.println(ob.equals(ob1));//false //true when 2nd return used here it checks for value
//        System.out.println(ob.hashCode()); // but both have different hashcode
//        System.out.println(ob1.hashCode());

//        System.out.println(ob2.equals(ob1));//true

//        System.out.println(ob instanceof ObjectDemo);
//        System.out.println(ob1 instanceof Object);

        System.out.println(ob.getClass().getName());
        System.out.println(ob.getClass());

    }
}
