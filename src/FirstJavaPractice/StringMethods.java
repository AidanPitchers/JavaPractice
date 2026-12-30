package FirstJavaPractice;
public class StringMethods {
    public static void main() {
        String sentence = "Hi my name is Aidan";

        int length = sentence.length();
        char C = sentence.charAt(0);
        int index = sentence.indexOf("A");
        int last = sentence.lastIndexOf("n");

        String Upper = sentence.toUpperCase();
        String Lower = sentence.toLowerCase();
        String WhiteSpace = "    Hi my name is Aidan       ";
        String Trimmed = WhiteSpace.trim();
        Trimmed = Trimmed.replace("a","O"); // replaces all of them
        System.out.println("length = " + length);
        System.out.println("index = " + index);
        System.out.println("last = " + last);
        System.out.println("Upper = " + Upper);
        System.out.println("Lower = " + Lower);
        System.out.println("Trimmed = " + Trimmed);
        System.out.println("Sentence is empty:" + sentence.isEmpty());
        System.out.println("Does sentence have A: " + sentence.contains("A"));

        if(sentence.equals("Hi my name is not Aidan")){ // opposite = sentence.equalsIgnoreCase("Hi my name is not Aidan")
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }



    }
}
