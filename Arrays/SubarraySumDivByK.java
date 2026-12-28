import java.util.HashMap;
import java.util.Map;

public class SubarraySumDivByK {
    public int subarraySumDivK(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        freqMap.put(0, 1);
        int cur = 0;
        int count = 0;

        for (int num : nums) {
            cur = (cur + num) % k;
            if (cur < 0) {
                cur += k;
            }
            count += freqMap.getOrDefault(cur, 0);
            freqMap.put(cur, freqMap.getOrDefault(cur, 0) + 1);
        }

        return count;
    }
}
