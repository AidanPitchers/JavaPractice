package FirstJavaPractice;
import java.util.Random;

import static java.lang.Math.random;

public class RandomNum{

    public static void main() {
        Random random = new Random();

        int dice = random.nextInt(1,7); // (int included, int not included)
        double frac = random.nextDouble();
        boolean isTrue = random.nextBoolean();
        
        System.out.println("Dice = " + dice);
        System.out.println("frac = " + frac);
        System.out.println("isTrue = " + isTrue);
    }
}
