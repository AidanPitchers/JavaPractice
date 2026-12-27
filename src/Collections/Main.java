package Collections;

public class Main {
    /*
    Wrapper Classes
    Allows primitive values(int,char,boolean,double) to be used as objects.
    "Wrap them in an object"
    Generally, dont wrap primitives unless you need an object.
    Allows use of Collections Framework and static Utility Methods.
     */
    public static void main() {

        //autoboxing
        Integer a = 123;
        Double b = 3.14;
        Character c = '$';
        Boolean d = true;
        String e = "Pizza";

        //unboxing
        //taking a wrapper and changing it back to its primitive
        int x = a;

        String f = Integer.toString(234);
        String g = Double.toString(3.14);
        String h = Character.toString('R');
        String i = Boolean.toString(false);

        String y = f + g + h + i;
        System.out.println(y);

        int j = Integer.parseInt("123");
        double k = Double.parseDouble("3.13");
        char l = "Pizza".charAt(0);
        boolean m = Boolean.parseBoolean("true");
        System.out.println(Character.isLetter(l));
        System.out.println(Character.isUpperCase(l));

    }
}
