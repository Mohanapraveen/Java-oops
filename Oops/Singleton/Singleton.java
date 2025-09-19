package Oops.Singleton;

//https://chatgpt.com/share/68185c55-80c0-8009-b969-dd22c80c321d

public class Singleton {
    private Singleton(){
// here we're setting constructor as private,so it cannot be called or used in Main() as
        //Singleton obj=new Singleton();
    }
    //we are creating the instance  // Holds the one-and-only object;
    private static Singleton instance;
    public static Singleton getInstance(){
        //here er checking any instance is created or not
        if(instance == null){
            instance=new Singleton();
        }
        return instance;
    }
}
