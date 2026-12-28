import java.util.*;

public class SubArrysWithKDifferentIntegers {
    public int subarraysWithKDistinct(int[] nums, int k) {
        
        int goodSubArrays = 0;
        Map<Integer, Integer> uniqueInCurrentWindow = new HashMap<>();

        int l = 0;

        for(int r = 0; r < nums.length; r++){

            // add to window
            uniqueInCurrentWindow.put(nums[r], uniqueInCurrentWindow.getOrDefault(nums[r], 0)+1);

            if(uniqueInCurrentWindow.size() == k) goodSubArrays++;

            // window is valid if set contains element equal to k
            while(uniqueInCurrentWindow.size() > k){
                goodSubArrays++;

                uniqueInCurrentWindow.put(nums[l], uniqueInCurrentWindow.getOrDefault(nums[l], 0) - 1);
                l++;

            }
        }



        return goodSubArrays;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 1, 2, 3};
        int k = 2;
        SubArrysWithKDifferentIntegers s = new SubArrysWithKDifferentIntegers();
        System.out.println(s.subarraysWithKDistinct(nums, k));
    }
}
