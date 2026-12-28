package Exceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    /*
    Exceptions
    usually for diving by zero, files not found or a mismatch input
    Dangerous code should be surrounded by a try{} block
    try{}, catch{}, finally{}
     */
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        double a;
            try{
                System.out.print("Please enter value A: ");
                a = scanner.nextInt();
                if (a == 0){
                    throw new ArithmeticException();
                }
                System.out.println(100/a);
            } catch (InputMismatchException e) { // can use "Exception" for any type of Error
                                                 // but its broad and user wont know what went wrong
                System.out.println(e);
            }
            catch (ArithmeticException e){ // div by 0 as double so its infinity not error
                System.out.println(e + ": You cant divide by zero");
            }
            catch (Exception e){
                System.out.println("something went wrong");
            }
            finally {
                System.out.println("This will always execute");
            }



        scanner.close();
    }
}
