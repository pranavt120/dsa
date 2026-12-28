import java.util.ArrayList;
import java.util.List;

public class MergeSort {
    public List<Integer> merge(List<Integer> arr1, List<Integer> arr2) {
        List<Integer> sorted = new ArrayList<>();
        int ptr1 = 0;
        int ptr2 = 0;

        while (ptr1 < arr1.size() && ptr2 < arr2.size()) {
            if (arr1.get(ptr1) <= arr2.get(ptr2)) {
                sorted.add(arr1.get(ptr1));
                ptr1++;
            } else {
                sorted.add(arr2.get(ptr2));
                ptr2++;
            }
        }

        while (ptr1 < arr1.size()) {
            sorted.add(arr1.get(ptr1));
            ptr1++;
        }

        while (ptr2 < arr2.size()) {
            sorted.add(arr2.get(ptr2));
            ptr2++;
        }

        return sorted;
    }

    public List<Integer> sortArray(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for (int num : nums) {
            list.add(num);
        }
        return mergeSortHelper(list);
    }

    private List<Integer> mergeSortHelper(List<Integer> nums) {
        if (nums.size() <= 1) {
            return nums;
        }

        int mid = nums.size() / 2;
        List<Integer> left = new ArrayList<>(nums.subList(0, mid));
        List<Integer> right = new ArrayList<>(nums.subList(mid, nums.size()));

        left = mergeSortHelper(left);
        right = mergeSortHelper(right);

        return merge(left, right);
    }

    public static void main(String[] args) {
        MergeSort sol = new MergeSort();
        int[] nums = {5, 2, 3, 1};
        System.out.println(sol.sortArray(nums));
    }
}
