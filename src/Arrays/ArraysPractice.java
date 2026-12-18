package Arrays;

import java.util.Arrays;
public class ArraysPractice {
    public static void main() {
        String[] fruits;
        int size = 5;

        fruits = new String[5];
        fruits[0] = "Apple";
        fruits[1] = "Banana";
        fruits[2] = "Orange";

        int numOfFruits = fruits.length;
        System.out.println("numOfFruits = " + numOfFruits);
        Arrays.sort(fruits,0, 3);
        //Arrays.fill(fruits, "pineapple");
        for (String i : fruits) {
            System.out.println(i);

        }
    }
}
