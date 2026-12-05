import java.util.ArrayList;
import java.util.List;

public class MyHashSet {
    private static final int KEY_SPACE = 1099;
    private List<List<Integer>> buckets;

    public MyHashSet() {
        buckets = new ArrayList<>();
        for (int i = 0; i < KEY_SPACE; i++) {
            buckets.add(new ArrayList<>());
        }
    }

    private int hashKey(int key) {
        return key % KEY_SPACE;
    }

    public void add(int key) {
        int bucketIdx = hashKey(key);
        if (!buckets.get(bucketIdx).contains(key)) {
            buckets.get(bucketIdx).add(key);
        }
    }

    public void remove(int key) {
        int bucketIdx = hashKey(key);
        buckets.get(bucketIdx).remove(Integer.valueOf(key));
    }

    public boolean contains(int key) {
        return buckets.get(hashKey(key)).contains(key);
    }
}
