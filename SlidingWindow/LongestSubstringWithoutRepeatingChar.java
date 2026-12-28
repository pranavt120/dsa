import java.util.*;

class LongestSubstringWithoutReapeatingChar{

    public int lengthOfLongestSubstring(String s) {
        Set<Character> seen = new HashSet<>();
        int l=0;
        int maxLen = 0;

        for(int r = 0; r < s.length(); r++){

            while(seen.contains(s.charAt(r))){
                seen.remove(s.charAt(l));
                l += 1;
            }

            seen.add(s.charAt(r));

            maxLen = Math.max(maxLen, r - l + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        
        String s = "zxyzxy";
        String s2 = "xxxxx";
        LongestSubstringWithoutReapeatingChar l = new LongestSubstringWithoutReapeatingChar();

        System.out.println(l.lengthOfLongestSubstring(s2));
    }
}