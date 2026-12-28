package binarySearch;

import java.util.function.IntPredicate;

public class FirstAndLastPosSortedArray {
    public int[] searchRange(int[] nums, int target) {
        int n = nums.length;
        int left = firstTrue(0, n, i -> nums[i] >= target);
        if (left == n || nums[left] != target) return new int[]{-1, -1};
        int right = firstTrue(left, n, i -> nums[i] > target) - 1;
        return new int[]{left, right};
    }

    private int firstTrue(int lo, int hi, IntPredicate pred) {
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (pred.test(mid)) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }
}
