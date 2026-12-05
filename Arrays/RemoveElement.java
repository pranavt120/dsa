public class RemoveElement {
    public int removeElement(int[] nums, int val) {
        int writePtr = 0;
        int idx = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[i] = nums[writePtr];
                writePtr++;
                idx++;
            }
        }

        return idx;
    }
}
