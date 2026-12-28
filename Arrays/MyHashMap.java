import java.util.ArrayList;
import java.util.List;

public class MyHashMap {
    private static final int KEY_SPACE = 1099;
    private List<List<Pair>> buckets;

    private static class Pair {
        int key;
        int value;

        Pair(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    public MyHashMap() {
        buckets = new ArrayList<>();
        for (int i = 0; i < KEY_SPACE; i++) {
            buckets.add(new ArrayList<>());
        }
    }

    private int hashKey(int key) {
        return key % KEY_SPACE;
    }

    public void put(int key, int value) {
        int bucketIdx = hashKey(key);
        List<Pair> bucket = buckets.get(bucketIdx);

        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i).key == key) {
                bucket.get(i).value = value;
                return;
            }
        }

        bucket.add(new Pair(key, value));
    }

    public int get(int key) {
        int bucketIdx = hashKey(key);
        List<Pair> bucket = buckets.get(bucketIdx);

        for (Pair pair : bucket) {
            if (pair.key == key) {
                return pair.value;
            }
        }

        return -1;
    }

    public void remove(int key) {
        int bucketIdx = hashKey(key);
        List<Pair> bucket = buckets.get(bucketIdx);

        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i).key == key) {
                bucket.remove(i);
                return;
            }
        }
    }
}
