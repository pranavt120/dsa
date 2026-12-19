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
}