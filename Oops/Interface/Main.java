package Oops.Interface;

public interface Main {
    public static void main(String[] args) {
        RemoteControl ob=new Tv();
        RemoteControl ob1=new AC();
        ob.turnOn();
        ob1.turnOn();
        ob.turnOff();
        ob1.turnOff();
    }
}
