package HashMap;

import java.util.*;

public class ImplementationManually {

    static class HashMapImp<K, V> {

        public static final int DEFAULT_CAPACITY = 4;
        public static final float DEFAULT_LOAD_FACTOR = 0.75f;

        private class Node {
            K key;
            V value;
            Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int n; // for counting no of entries
        private LinkedList<Node>[] buckets;

        public HashMapImp() {
            initBuckets(DEFAULT_CAPACITY);
        }

        private void initBuckets(int N) {
            buckets = new LinkedList[N];
            for (int i = 0; i < buckets.length; i++) {
                buckets[i] = new LinkedList<>();
            }
        }

        private int hashFunction(K key) {
            int hc = key.hashCode();
            return (Math.abs(hc)) % buckets.length;
        }

        private int searchBucket(LinkedList<Node> ll, K key) {
            for (int i = 0; i < ll.size(); i++) {
                if (ll.get(i).key.equals(key)) {
                    return i;
                }
            }
            return -1;
        }

        private void rehash() {
            LinkedList<Node>[] oldBuckets = buckets;
            initBuckets(oldBuckets.length * 2);
            n = 0;

            for (LinkedList<Node> oldBucket : oldBuckets) {
                for (Node node : oldBucket) {
                    put(node.key, node.value);
                }
            }
        }

        public void put(K key, V value) {
            int bucketIndex = hashFunction(key);
            LinkedList<Node> currentBucket = buckets[bucketIndex];
            int nodeIndex = searchBucket(currentBucket, key);

            if (nodeIndex == -1) {
                Node newNode = new Node(key, value);
                currentBucket.add(newNode);
                n++;

                double loadFactor = (double) n / buckets.length;
                if (loadFactor > DEFAULT_LOAD_FACTOR) {
                    rehash();
                }
            } else {
                Node currentNode = currentBucket.get(nodeIndex);
                currentNode.value = value;
            }
        }

        public V get(K key) {
            int bucketIndex = hashFunction(key);
            LinkedList<Node> currentBucket = buckets[bucketIndex];
            int nodeIndex = searchBucket(currentBucket, key);

            if (nodeIndex != -1) {
                return currentBucket.get(nodeIndex).value;
            }
            return null;
        }

        public V remove(K key) {
            int bucketIndex = hashFunction(key);
            LinkedList<Node> currentBucket = buckets[bucketIndex];
            int nodeIndex = searchBucket(currentBucket, key);

            if (nodeIndex != -1) {
                Node currentNode = currentBucket.get(nodeIndex);
                V val = currentNode.value;
                currentBucket.remove(nodeIndex);
                n--;
                return val;
            }
            return null;
        }

        public int size() {
            return n;
        }
    }

    public static void main(String args[]) {
        HashMapImp<Integer, Integer> map = new HashMapImp<>();
        map.put(1, 2006);
        map.put(2, 2007);
        map.put(3, 2008);
        map.put(4, 2009);
        map.put(5, 2010);
        map.put(6, 2011); // This will trigger a rehash

        System.out.println("Size of the map: " + map.size());
        System.out.println("Value for key 3: " + map.get(3));
        System.out.println("Removing key 4: " + map.remove(4));
        System.out.println("Value for key 4 after removal: " + map.get(4));
        System.out.println("Final size: " + map.size());
    }
}