import java.util.HashMap;
import java.util.Map;

public  class LongestRepeatingCharReplacement {
    // Brute force approach
    public int characterReplacement(String s, int k) {
        int l = 0, max_freq = 0, best = 0;
        Map<Character, Integer> freqMap = new HashMap<>();

        for(int r = 0; r < s.length(); r ++){
            freqMap.put(s.charAt(r), freqMap.getOrDefault(s.charAt(r), 0) + 1);
            max_freq = Math.max(max_freq, freqMap.get(s.charAt(r)));

            while((r - l + 1) - max_freq > k){
                freqMap.put(s.charAt(l), freqMap.getOrDefault(s.charAt(l), 0) - 1);
                l += 1;
            }

            best = Math.max(best, r - l + 1);
        }

        return best;
        
    }

    public static void main(String[] args) {
        LongestRepeatingCharReplacement sol = new LongestRepeatingCharReplacement();
        System.out.println(sol.characterReplacement("AABABBA", 1));
    }
}


