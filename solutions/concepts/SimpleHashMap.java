package concepts;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 39: HASHMAP INTERNALS. See lessons/39.md. */
public class SimpleHashMap<K,V> {
    private static class Entry<K, V> {
            final K key; V value; Entry<K, V> next;
            Entry(K k, V v, Entry<K, V> n) { key = k; value = v; next = n; }
        }

        @SuppressWarnings("unchecked")
        private Entry<K, V>[] buckets = (Entry<K, V>[]) new Entry[16];

        // Turn any hashCode into a valid bucket index. "& 0x7fffffff" clears
        // the sign bit so negative hash codes don't give negative indexes.
        private int indexFor(Object key) {
            int h = (key == null) ? 0 : key.hashCode();
            return (h & 0x7fffffff) % buckets.length;
        }

        public V get(K key) {
            // Walk the chain in the bucket, comparing with equals().
            for (Entry<K, V> e = buckets[indexFor(key)]; e != null; e = e.next) {
                if (Objects.equals(e.key, key)) return e.value;
            }
            return null;                               // key not present
        }

        public void put(K key, V value) {
            int i = indexFor(key);
            for (Entry<K, V> e = buckets[i]; e != null; e = e.next) {
                if (Objects.equals(e.key, key)) {      // key exists: overwrite
                    e.value = value;
                    return;
                }
            }
            // New key: insert at the head of the bucket's chain (O(1)).
            buckets[i] = new Entry<>(key, value, buckets[i]);
        }
}
