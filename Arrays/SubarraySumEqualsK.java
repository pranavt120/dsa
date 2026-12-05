import java.util.HashMap;
import java.util.Map;

public class SubarraySumEqualsK {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        freqMap.put(0, 1);
        int cur = 0;
        int count = 0;

        for (int num : nums) {
            cur += num;
            count += freqMap.getOrDefault(cur - k, 0);
            freqMap.put(cur, freqMap.getOrDefault(cur, 0) + 1);
        }

        return count;
    }
}
