import java.util.HashMap;

public class HashMapExample {
    static void main() {
        // HashMap - data structure that stores key-values
        // Key are unique, values can be duplicated
        // Does not maintain order and are memory efficient

        HashMap<String, Double> map = new HashMap<>();

        map.put("apple", 13.5);
        map.put("banana", 15.5);

        System.out.println(map);
        System.out.println(map.get("apple"));
        System.out.println(map.keySet());
    }
}
