package TwoDArrays;

public class TwoDArrayPractice {
    public static void main() {
        String[] fruits = {"Apple", "Orange", "Banana"};
        String[] meats = {"Beef", "Chicken", "Lamb"};
        String[] spice = {"Garlic", "Onion", "Salt", "Pepper"};
        String[][] groceries = {fruits,meats,spice};

        for(int i = 0; i < groceries.length; i++){
            for (int j = 0; j < groceries[i].length;j++){
                System.out.printf("Index %d: %s;",j, groceries[i][j]);
                System.out.println(i + " " + j);
            }
            System.out.println();

        }

    }
}
