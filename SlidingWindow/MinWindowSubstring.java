import java.util.Arrays;
import java.util.stream.IntStream;

public class MinWindowSubstring {

    public String minWindow(String s, String t) {

        int minWindowSize = t.length();
        String minSubStr = "";
        int matches = 0;

        if(minWindowSize > s.length()) return minSubStr;

        int[] need = new int[128];
        int[] window = new int[128];

        int bestStart = 0, bestLen = Integer.MAX_VALUE;

        for(int i=0;i < minWindowSize; i++){
            need[t.charAt(i) - 'A']++;
        }

        int l = 0;
        for(int r = 0; r < s.length(); r++){
            int charNum = s.charAt(r) - 'A';
            window[charNum]++;

            if(window[charNum] <= need[charNum]) matches++;


            while(matches == minWindowSize){

                // INVARIANT: s[l..r] covers t
                // record FIRST, while valid
                if (r - l + 1 < bestLen) {                
                    bestLen = r - l + 1;
                    bestStart = l;
                }

                int removeChar = s.charAt(l) - 'A';
                window[removeChar]--;

                if(window[removeChar] < need[removeChar]) matches--;
                l++;

                
            }
        }

        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
        
        
    }
    
}
