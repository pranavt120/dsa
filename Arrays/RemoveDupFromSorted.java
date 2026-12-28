public class RemoveDupFromSorted {
    public int[] removeDup(int[] arr) {
        int ptr1 = 0;
        int ptr2 = 1;

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[ptr1] != arr[ptr2]) {
                arr[ptr1 + 1] = arr[ptr2];
                ptr1++;
                ptr2++;
            } else {
                ptr2++;
            }
        }

        return arr;
    }
}
