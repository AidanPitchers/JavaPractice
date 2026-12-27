package ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
    //ArrayList = resizable array that stores objects(autoboxing).
    // Arrays are fixed in size but the ArrayLists can change

    public static void main() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(5);
        list.add(1);
        list.set(1,7);
        list.remove(0);//removes index of
        System.out.println(list);
        System.out.println(list.get(0));//gets item at that index
        System.out.println(list.size());
        Collections.sort(list);
    }



}
