package Oops.Interface;

interface RemoteControl {
    public abstract void turnOn(); // this public and abstract is not necessary here
    void turnOff();
    static final int num = 0; //should be initialized as all variable are static
//   num=0;// variables also are by default final

}
class Tv implements RemoteControl{
    public void turnOn(){
        System.out.println("Tv is On!!");
        System.out.println(num);
    }
    public void turnOff(){
        System.out.println("Tv is Off!!");
    }

}
class AC implements RemoteControl{
    public void turnOn(){
        System.out.println("Ac is On!!");
    }
    public void turnOff(){
        System.out.println("Ac is Off!!");
    }
}

