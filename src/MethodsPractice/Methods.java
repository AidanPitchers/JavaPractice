package MethodsPractice;

public class Methods {
    public static void main() {
        MerryChrismas("Courtney");
        MerryChrismas("Aidan");
        System.out.println(Square(5));
        System.out.println("CheckAge(18) = " + CheckAge(18));
    }
    static void MerryChrismas(String name){
        System.out.println("Merry Christmas " + name);
    }
    static double Square(int num){
        return num * num;
    }
    static boolean CheckAge(int age){
        return (age >= 18)? true:false;
    }
}
