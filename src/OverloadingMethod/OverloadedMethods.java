package OverloadingMethod;

public class OverloadedMethods {
    public static void main() {
        System.out.println(add(1,3,4));
    }
    //can have the same name of method but different amount of parameters
    static double add(double a, double b){
        return a + b;
    }
    static double add(double a, double b, double c){
        return a + b + c;
    }
}
