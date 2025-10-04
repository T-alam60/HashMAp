package HashMap;
import java.util.*;

public class HashMapImplation {

    // Generic HashMap class
    static class HashMap<K, V> {

        // Node class to store key-value pairs
        private class Node {
            K key;
            V value;

            public Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int n; // Number of elements in the map
        private int N; // Number of buckets
        private LinkedList<Node>[] buckets; // Array of LinkedLists for chaining

        // Constructor
        @SuppressWarnings("unchecked")
        public HashMap() {
            this.N = 4; // initial number of buckets
            this.buckets = new LinkedList[N]; // creting a ll 
            for (int i = 0; i < N; i++) {
                buckets[i] = new LinkedList<>();
            }
            this.n = 0; // initially empty
        }

        // Hash function to find bucket index
        private int hashFunction(K key) {
            int bi = key.hashCode(); // get hashCode
            return Math.abs(bi) % N; // map to bucket index
        }

        // Search for a key in a particular bucket
        private int searchInLL(K key, int bi) {
            LinkedList<Node> ll = buckets[bi]; // take a temp ll for traving  it 
            for (int i = 0; i < ll.size(); i++) {
                // Use equals to compare values (not ==)
                if (ll.get(i).key.equals(key)) {
                    return i; // index found
                }
            }
            return -1; // not found
        }

        // Rehashing: double bucket size and reinsert all elements
        @SuppressWarnings("unchecked")
        private void rehash() {
            LinkedList<Node>[] oldBucket = buckets; // crete a new list  and  store the old  value in it 

            N = N * 2; // double the number of buckets
            buckets = new LinkedList[N]; // new bukets crete 
            for (int i = 0; i < N; i++) {
                buckets[i] = new LinkedList<>(); // 
            }

            n = 0; // reset size before reinserting
            // reinsert all old elements
            for (LinkedList<Node> ll : oldBucket) {
                for (Node node : ll) {
                    put(node.key, node.value);
                }
            }
        }

        // Add or update a key-value pair
        public void put(K key, V value) {
            int bi = hashFunction(key); // find bucket
            int di = searchInLL(key, bi); // search key in bucket

            if (di == -1) {
                // key doesn't exist, add new node
                buckets[bi].add(new Node(key, value));
                n++;
            } else {
                // key exists, update value
                buckets[bi].get(di).value = value;
            }

            // Check load factor and rehash if needed
            double lambda = (double) n / N;
            if (lambda > 2.0) {
                rehash();
            }
        }

        // Check if a key exists
        public boolean containsKey(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);
            return di != -1;
        }

        // Remove a key and return its value
        public V remove(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if (di == -1) {
                return null; // key doesn't exist
            } else {
                Node node = buckets[bi].remove(di);
                n--;
                return node.value;
            }
        }

        // Get value for a key
        public V get(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if (di == -1) {
                return null; // key not found
            } else {
                return buckets[bi].get(di).value;
            }
        }

        // Return all keys in the map
        public ArrayList<K> keySet() {
            ArrayList<K> keys = new ArrayList<>();
            for (LinkedList<Node> ll : buckets) {
                for (Node node : ll) {
                    keys.add(node.key);
                }
            }
            return keys;
        }

        // Check if map is empty
        public boolean isEmpty() {
            return n == 0;
        }
    }

    // Main method to test HashMap
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();

        // Add some key-value pairs
        map.put("India", 190);
        map.put("China", 200);
        map.put("US", 50);

        // Print all keys and values
        ArrayList<String> keys = map.keySet();
        for (String key : keys) {
            System.out.println(key + " " + map.get(key));
        }

        // Remove a key
        map.remove("India");
        System.out.println(map.get("India")); // should print null
    }
}
