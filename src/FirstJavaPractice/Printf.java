package FirstJavaPractice;

public class Printf {
    public static void main() {
        String name = "Aidan";
        int age = 21;
        double average = 78.2;
        char curr = 'R';
        /*
        %[flags][width][.precision][specifier-character]
        [flags]
        + = output a plus
        , = comma grouping seperator
        - = negative numbers are enclosed in ()
        space = display a - if negative, space if positive
        [width]
        0 = zero padding
        number = right justified padding
        negative number = left justified padding
        [.precision]
        . then how many decimal places
        [specifier-character]
        string %s
        char %c
        int %d
        double %f
        boolean %b
        */
        System.out.printf("Hello %s\n", name);
        System.out.printf("You are %d years old\n", age);

        int price1 = 10;
        int price2 = 200;
        int price3 = 3000;

        System.out.printf("price1 = %4d\n",price1);
        System.out.printf("price2 = %4d\n",price2);
        System.out.printf("price3 = %4d\n",price3);

    }
}
