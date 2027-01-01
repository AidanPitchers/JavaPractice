package HashMaps;

import java.util.HashMap;

public class Main {
    public static void main() {
        /*
        HashMap =   A data structure that stores key-value pairs
                    Keys are unique, but Values can be duplicated
                    Does not maintain any order, but lis memory efficient
                    HashMap<Key, Value>
         */
        HashMap<String,Double> map = new HashMap<>();
        map.put("apple", 4.5);
        map.put("banana", 3.0);
        map.put("orange", 2.0);

        System.out.println(map.get("apple"));
    }
}
