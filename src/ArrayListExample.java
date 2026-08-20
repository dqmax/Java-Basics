import java.util.ArrayList;
import java.util.Collections;

public class ArrayListExample {
    static void main() {
        // ArrayList - resizable array that stores objects
        // Arrays are fixed in size, but arraylist can change.

        ArrayList<String> list = new ArrayList<>();
        list.add("live");
        list.add("evil");
        list.add("vile");

        Collections.sort(list);
        System.out.println(list);
    }
}
