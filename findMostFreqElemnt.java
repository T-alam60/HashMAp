package HashMap;
import java.util.*;

public class findMostFreqElemnt {
    public static void main(String[] args) {
        // Input array
        int[] arr = {1, 1, 1, 1, 1, 2, 3, 3, 4, 5, 6};

        // Create a HashMap to store element frequency
        // Key = array element, Value = frequency count
        Map<Integer, Integer> k = new HashMap<>();

        // Count frequency of each element in the array
        for (int ele : arr) {
            if (!k.containsKey(ele)) {
                // If element is not present in the map, add it with frequency 1
                k.put(ele, 1);
            } else {
                // If element is already present, increment its frequency by 1
                k.put(ele, k.get(ele) + 1);
            }
        }

        // Print the frequency map
        System.out.println(k); // Example output: {1=5, 2=1, 3=2, 4=1, 5=1, 6=1}

        // Variables to track the most frequent element
        int freq = 0; // stores highest frequency
        int key = -1; // stores the element with highest frequency

        // Iterate through the HashMap entries
        // for (var i : k.entrySet()) {
        //     // Check if current element's frequency is higher than the current max frequency
        //     if (i.getValue() > freq) {
        //         freq = i.getValue(); // update max frequency
        //         key = i.getKey();    // update most frequent element
        //     }
        // }
        // Print the most frequent element
        //System.out.println(key); // Output: 1
       //
        System.out.println("it accure "+freq + " time"); // Output: 

        // we can also use another method of printing 
        for (var ke : k.keySet()) {
            if(k.get(ke) > freq){
                freq = k.get(ke);
                key = ke;
            }
            
        }
        System.out.printf("the element %d are accure at %d time ", freq,key);

    }
}
