public class MaximumAvgSubarray {
    public double findMaxAverage(int[] nums, int k) {
        int window = 0;
        for (int i = 0; i < k; i++) {
            window += nums[i];
        }
        double best = window;

        for (int r = k; r < nums.length; r++) {
            window += nums[r] - nums[r - k];
            best = Math.max(window, best);
        }

        return best / k;
    }

    public static void main(String[] args) {
        MaximumAvgSubarray sol = new MaximumAvgSubarray();
        System.out.println(sol.findMaxAverage(new int[]{1, 12, -5, -6, 50, 3}, 4));
    }
}
