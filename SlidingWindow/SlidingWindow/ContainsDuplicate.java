package SlidingWindow;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {
    // O(n log n) time, O(1) space with sorting
    public boolean containsDuplicateSorted(int[] nums) {
        if (nums.length == 0 || nums.length == 1) {
            return false;
        }

        Arrays.sort(nums);
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                return true;
            }
        }

        return false;
    }

    // O(n) space with O(n) time complexity using HashSet
    public boolean containsDuplicateSet(int[] nums) {
        if (nums.length == 0 || nums.length == 1) {
            return false;
        }

        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (seen.contains(num)) {
                return true;
            }
            seen.add(num);
        }

        return false;
    }
}
