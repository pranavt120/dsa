import java.util.Arrays;

class PermutationInString {

    public boolean checkInclusion(String s1, String s2) {
        int k = s1.length();

        if(k > s2.length()) return false;

        int[] need = new int[26]; // int[] default values are 0
        int[] window = new int[26];

        // create first window equal to the size of s1
        for(int i = 0 ; i<k;i++ ){
            need[s1.charAt(i) -  'a']++;
            window[s2.charAt(i) - 'a']++;
        }

        if(Arrays.equals(window, need)) return true;

        // slide this fixed size window to check other permutations

        for(int r = k; r < s2.length(); r++){
            // add coming element
            window[s2.charAt(r) -  'a']++;
            
            // remove first element
            window[s2.charAt(r - k) - 'a']--;

            if(Arrays.equals(window, need)) return true;
        }

        return false;

    }

    public boolean checkInclusion1(String s1, String s2) {
    int k = s1.length();
    if (k > s2.length()) return false;

    int[] need = new int[26], window = new int[26];
    for (char c : s1.toCharArray()) need[c - 'a']++;      // build need FIRST

    int matches = 0;
    for (int r = 0; r < s2.length(); r++) {
        int in = s2.charAt(r) - 'a';
        window[in]++;
        if (window[in] <= need[in]) matches++;             // needed copy

        if (r >= k) {                                      // window too big: drop left
            int out = s2.charAt(r - k) - 'a';
            window[out]--;
            if (window[out] < need[out]) matches--;        // lost a needed copy
        }
        // INVARIANT: window == counts of s2[max(0, r-k+1) .. r]
        if (matches == k) return true;
    }
    return false;
}
}