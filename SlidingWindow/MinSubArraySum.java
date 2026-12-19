package SlidingWindow;

public class MinSubArraySum {
    
    public int minSubArrayLen(int target, int[] nums) {

        int l = 0, window_sum = 0, min_size = Integer.MAX_VALUE;

        for(int r = 0; r < nums.length; r++){
            window_sum += nums[r];

            while( window_sum >= target){
                
                min_size = Math.min(min_size, r - l + 1);
                
                window_sum -= nums[l];
                l += 1;
            }
        }


        return min_size == Integer.MAX_VALUE ? 0 : min_size;
           
    }

    public static void main(String[] args) {
        MinSubArraySum ms = new MinSubArraySum();
        int target = 7;
        int[] nums = {2,3,1,2,4,3};

        int[] nums2 = {1,4,4};
        int target2 = 4;

        int target3 = 11;
        int[] nums3 = {1,1,1,1,1,1,1,1};

        System.out.println(ms.minSubArrayLen(target3, nums3));
        
    }
}
