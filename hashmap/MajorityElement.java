package hashmap;

import java.util.HashMap;
import java.util.Set;

public class MajorityElement {
    public static void main(String[] args) {// O(n)
        int arr[] = { 1, 3, 2, 5, 1, 3, 1, 5, 1 };
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            // if (map.containsKey(arr[i])) {
            // map.put(arr[i], map.get(arr[i]) + 1);//idhr freq of number add kr rhe hai

            // } else {
            // map.put(arr[i], 1);
            // }

            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);// same code in single line
        }
        System.out.println();

        // Set<Integer> keySet = map.keySet(); // can declare like this or directly
        // declare it in the loop
        for (Integer key : map.keySet()) {
            if (map.get(key) > arr.length / 3) {// sirf voh print krna hai jiski value n/3 se badi hai
                System.out.println(key);
            }
        }
    }
}
