package Substrings;

public class Substring {
    public static void main() {
        String sen = "Hi my name is courtney pickl";
        String email = "aidrosspitchers@gmail.com";
        String name = sen.substring(5);
        String domain = email.substring(email.indexOf("@") + 1);
        System.out.println(name);
        System.out.println("domain = " + domain);
    }
}
