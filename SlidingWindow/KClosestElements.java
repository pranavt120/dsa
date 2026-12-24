import java.util.*;

public class KClosestElements {
    
   public List<Integer> findClosestElements(int[] arr, int k, int x) {
    int l = 0;
    // slide right while the element past the window is strictly better
    while (l + k < arr.length && x - arr[l] > arr[l + k] - x) l++;
    List<Integer> res = new ArrayList<>();
    for (int i = l; i < l + k; i++) res.add(arr[i]);
    return res;
    }

    public static void main(String[] args) {
        KClosestElements k = new KClosestElements();
        int[] arr = {2,4,5,8};
        System.out.println(k.findClosestElements(arr, 2, 6));
    }
}
