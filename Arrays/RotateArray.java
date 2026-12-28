public class RotateArray {
    public void rotate(int[] nums, int k) {
        int lastEl = nums[0];
        int lastIdx = 0;
        int nextIdx = k;

        for (int i = 0; i < nums.length; i++) {
            int temp = nums[nextIdx];
            nums[nextIdx] = lastEl;
            lastEl = temp;

            lastIdx = (lastIdx + k) % nums.length;
            nextIdx = (lastIdx + k) % nums.length;
        }
    }
}
