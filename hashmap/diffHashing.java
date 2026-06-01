package hashmap;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class diffHashing {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();
        lhm.put("India", 100);
        lhm.put("China", 150);
        lhm.put("US", 50);

        TreeMap<String, Integer> tm = new TreeMap<>();
        tm.put("India", 100);
        tm.put("China", 150);
        tm.put("US", 50);

        HashSet<Integer> set = new HashSet<>();

        set.add(1);
        set.add(2);
        set.add(4);
        set.add(2);
        set.add(1);

        System.out.println(set);// 1,2 wont be printed twice
        System.out.println(set.size());// size will be 3
        // similarly we can remove and add here

    }
}
