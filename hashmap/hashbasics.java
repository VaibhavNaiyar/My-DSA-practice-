package hashmap;

import java.util.*;

public class hashbasics {
    public static void main(String[] args) {
        // create
        HashMap<String, Integer> hm = new HashMap<>();

        // insert -O(1)
        hm.put("India", 0);
        hm.put("China", 150);
        hm.put("US", 50);
        hm.put("Nepal", 19);
        hm.put("russia", 887);

        System.out.println();

        System.out.println(hm);

        // Get - O(1)
        int population = hm.get("India");
        System.out.println(population);

        // Contains key - O(1)
        System.out.println(hm.containsKey("India"));
        System.out.println(hm.containsKey("Indonasia"));

        // remove O(1)
        System.out.println(hm.remove("China"));
        System.out.println(hm);

        // size
        System.out.println(hm.size());

        // isEmpty
        System.out.println(hm.isEmpty());
        hm.clear();

        // new data set for iteration hashmap key set
        // Iterate
        Set<String> keys = hm.keySet();
        System.out.println(keys);

        for (String k : keys) {
            System.out.println("Key =" + k + ", Value=" + hm.get(k));
        }

    }
}
