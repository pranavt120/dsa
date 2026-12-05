public class MinSizeSubArraySum {
    public int minSubArrayLen(int target, int[] nums) {
        int window = 0;
        int l = 0;
        int best = Integer.MAX_VALUE;

        for (int r = 0; r < nums.length; r++) {
            window += nums[r];

            while (window >= target) {
                best = Math.min(best, r - l + 1);
                window -= nums[l];
                l++;
            }
        }

        return best == Integer.MAX_VALUE ? 0 : best;
    }

    public static void main(String[] args) {
        MinSizeSubArraySum sol = new MinSizeSubArraySum();
        System.out.println(sol.minSubArrayLen(7, new int[]{2, 3, 1, 2, 4, 3}));
    }
}
