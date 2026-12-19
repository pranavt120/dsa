import java.util.HashMap;
import java.util.Map;

public  class LongestRepeatingCharReplacement {
    // Brute force approach
    public int characterReplacement(String s, int k) {
        int l = 0, r = 0,  max_freq_in_window = 0,  best = 0;

        Map<Character, Integer> countMap = new HashMap<>();

        for(int i=0; i<s.length(); i++){
            countMap.put(s.charAt(i), countMap.getOrDefault(s.charAt(i), 0) + 1);
            max_freq_in_window = Math.max(max_freq_in_window, countMap.get(s.charAt(i)));

            while((r - l + 1) - max_freq_in_window > k){
                countMap.put(s.charAt(i), countMap.getOrDefault(s.charAt(i), 0) - 1);
                l += 1;
            }

            best = Math.max(best, r- l + 1);
        }

        return best;

        
    }

    public static void main(String[] args) {
        LongestRepeatingCharReplacement sol = new LongestRepeatingCharReplacement();
        System.out.println(sol.characterReplacement("ABAB", 2));
    }
}


