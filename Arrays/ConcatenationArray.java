public class ConcatenationArray {
    public int[] getConcatenation(int[] nums) {
        int[] arr2 = new int[2 * nums.length];
        int arrLen = nums.length;

        for (int i = 0; i < arrLen; i++) {
            arr2[i] = nums[i];
            arr2[i + arrLen] = nums[i];
        }

        return arr2;
    }
}
