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

        //map.remove("apple");

        System.out.println(map.get("apple"));

        System.out.println(map.containsKey("orange"));
        System.out.println(map.containsValue(1.5));
        map.replace("banana",4.0);
        System.out.println(map.size());
        System.out.println(map);

        for(String key: map.keySet()){
            System.out.println(key + " : " + map.get(key));

        }

    }
}
