package Oops.ExceptionHandling;

//import java.util.Exception;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Exception123 {
    public static void main(String[] args) {

        Scanner obj=new Scanner(System.in);

        try{
            int num=obj.nextInt();
            int b=10/0;
        }
        catch (ArithmeticException e){
            System.out.println("Arithmetic Exception:"+e);
        }
        catch (InputMismatchException e){
            System.out.println("InputMismatchException");
        }
        catch(Exception e){
            System.out.println(e);
        }
        System.out.println("Program ended");
    }
}
