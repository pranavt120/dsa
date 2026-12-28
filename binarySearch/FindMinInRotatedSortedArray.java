package binarySearch;

import java.util.function.IntPredicate;

public class FindMinInRotatedSortedArray {
    public int findMin(int[] nums) {
        int lo = 0; 
        int hi = nums.length - 1;
        int min = Integer.MAX_VALUE;

        while(lo <= hi){
            int mid = lo + (hi - lo) / 2;
            min = Math.min(min, nums[mid]);

            if(nums[lo] < nums[mid]){
                min = Math.min(min, nums[lo]);
                lo = mid + 1;
            }else{
                hi = mid - 1;
            }

        }

        return min;
    }

    public int findMin2(int[] nums){
        int lo = 0;
        int hi = nums.length - 1;

        int idx =  findMinFirstTemplate(lo, hi, (i) -> nums[i] <= nums[nums.length - 1]);
        return nums[idx];
    }

    public int findMinFirstTemplate(int lo, int hi, IntPredicate pred){

        while( lo < hi){
            int mid = lo + (hi-lo)/2;
            if(pred.test(mid)){
                hi =  mid;
            }else{
                lo = mid + 1;
            }
        }

        return lo;
    }


    public static void main(String[] args) {
        int[] nums = new int[]{3, 4, 5, 1, 2};
        int[] nums2 = new int[]{4,5,6,7,0,1,2};
        FindMinInRotatedSortedArray f = new FindMinInRotatedSortedArray();
        System.out.println(f.findMin2(nums2));
    }
}
