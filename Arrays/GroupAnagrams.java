import java.util.*;

public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramMap = new HashMap<>();

        for (String word : strs) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);

            anagramMap.putIfAbsent(sorted, new ArrayList<>());
            anagramMap.get(sorted).add(word);
        }

        return new ArrayList<>(anagramMap.values());
    }
}
