package binarySearch;

public class SearchInRotatedSortedArray {

     public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;

        while(low <= high){
            int mid = low + (high - low) / 2;

            if(target == nums[mid]) return mid;


            // find sorted side
            if(nums[low] <= nums[mid]){

                // check left sorted side first , the right to the mid if not found

                if(nums[low] <= target && target < nums[mid]){
                    high = mid - 1; // throw right side
                }else {
                    low = mid + 1; // throw left side
                }

            }else{
                // check right sorted side first , then left to the mid if not found
                if(nums[mid] < target && target <= nums[high] ){
                    low = mid + 1; // throw left side
                }else{
                    high = mid - 1; // throw right side
                }
            }
        }

        return -1;
    }
    
}
