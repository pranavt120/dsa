import java.util.HashMap;
import java.util.Map;

public class ContiguousArray {
    public int findMaxLength(int[] nums) {
        int maxLen = 0;
        int currSum = 0;
        Map<Integer, Integer> idxMap = new HashMap<>();
        idxMap.put(0, -1);

        for (int idx = 0; idx < nums.length; idx++) {
            currSum += (nums[idx] == 1) ? 1 : -1;
            if (idxMap.containsKey(currSum)) {
                maxLen = Math.max(maxLen, idx - idxMap.get(currSum));
            } else {
                idxMap.put(currSum, idx);
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {
        ContiguousArray sol = new ContiguousArray();
        int[] input = {0, 1, 1, 1, 1, 1, 0, 0, 0};
        System.out.println(sol.findMaxLength(input));
    }
}
