public class ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] alphArr = new int[26];

        for (char c : s.toCharArray()) {
            alphArr[Character.toLowerCase(c) - 'a']++;
        }

        for (char c : t.toCharArray()) {
            alphArr[Character.toLowerCase(c) - 'a']--;
        }

        for (int count : alphArr) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }
}
