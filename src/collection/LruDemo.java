package collection;
import java.util.*;

public class LruDemo {
        static class LruCache<k,v>extends LinkedHashMap<k,v>{
            private final int capacity;
            LruCache(int capacity) {
                super(16, 0.75f, true);                 // true means access order
                this.capacity = capacity;
            }
            @Override protected boolean removeEldestEntry(Map.Entry<k, v> eldest) {
                return size() > capacity;
            }
        }
        public static void main(String[] args) {
            LruCache<Integer, String> cache = new LruCache<>(2);
            cache.put(1, "one");
            cache.put(2, "two");
            cache.get(1);                               // 1 is now recently used
            cache.put(3, "three");                      // 2 is removed
            System.out.println(cache);
        }
    }

