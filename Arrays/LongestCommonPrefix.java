import java.util.Arrays;

public class LongestCommonPrefix {
    public static String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        Arrays.sort(strs);
        String prefix = "";
        String first = strs[0];
        String last = strs[strs.length - 1];

        for (int index = 0; index < first.length(); index++) {
            if (first.charAt(index) != last.charAt(index)) {
                break;
            }
            prefix += first.charAt(index);
        }

        return prefix;
    }

    public static void main(String[] args) {
        System.out.println(longestCommonPrefix(new String[]{"dog", "racecar", "car"}));
        System.out.println(longestCommonPrefix(new String[]{"flower", "flow", "flight"}));
    }
}
