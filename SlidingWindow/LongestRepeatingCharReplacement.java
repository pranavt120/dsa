import java.util.HashMap;
import java.util.Map;

public  class LongestRepeatingCharReplacement {
    // Brute force approach
    public int characterReplacement(String s, int k) {
        int best = 0, max_freq = 0 , l = 0;

        Map<Character, Integer> count = new HashMap<>();

        for(int r = 0; r< s.length(); r++){
            count.put(s.charAt(r), count.getOrDefault(s.charAt(r), 0) + 1);
            max_freq = Math.max(max_freq, count.get(s.charAt(r)));

//            when replacements are more than k, narrow down the window
            while(( r - l + 1) - max_freq > k){
                count.put(s.charAt(l), count.get(s.charAt(l)) - 1);
                l+= 1;
            }

            best = Math.max(best, r - l + 1);
        }

        return best;
    }

    public static void main(String[] args) {
        LongestRepeatingCharReplacement sol = new LongestRepeatingCharReplacement();
        System.out.println(sol.characterReplacement("ABAB", 2));
    }
}


