import java.util.*;
import java.util.Arrays;

public class AnagramAssignmentAdvanced {
    public static void main(String[] args) {
        // find group of anagram in a list (ex. live evil veil vile cat act)

        List<String> words = List.of(
                "Hello",
                "World",
                "Evil",
                "Live",
                "Veil",
                "Cat",
                "Act"
        );

        Map<String, List<String>> groups = new HashMap<>();

        for (String word : words) {
            char[] charArray = word.toLowerCase().toCharArray();
            Arrays.sort(charArray);

            String key = new String(charArray);

            if (!groups.containsKey(key)) {
                groups.put(key, new ArrayList<>());
            }
            groups.get(key).add(word.toLowerCase());
        }

        for (List<String> group : groups.values()) {
            if (group.size() > 1) {
                System.out.println(group);
            }
        }
    }
}