package GreedyAlgo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class ActivitySelection { // O(n)
    public static void main(String[] args) {
        int start[] = { 1, 3, 0, 5, 8, 5 };
        int end[] = { 2, 4, 6, 7, 9, 9 };

        // if not sorted then make a 2D array
        int activities[][] = new int[start.length][3];
        for (int i = 0; i < start.length; i++) {
            activities[i][0] = i;
            activities[i][2] = start[i];
            activities[i][2] = end[i];
        }

        // using lambda function also known as short form of a big fnc
        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));
        // in java comparator is an interface for sorting java objects

        // end time basis sort
        int maxAct = 0;
        ArrayList<Integer> ans = new ArrayList<>();

        // 1st activity
        maxAct = 1;
        // ans.add(0); // do this if its already sorted
        ans.add(activities[0][0]);
        // int lastEnd = end[0]; // same as above
        int lastEnd = activities[0][2];
        for (int i = 1; i < end.length; i++) {
            // if (start[i] >= lastEnd) {
            // // activity select
            // maxAct++;
            // ans.add(i);
            // lastEnd = end[i];
            // }

            if (activities[i][1] >= lastEnd) {
                // activitiese select
                maxAct++;
                ans.add(activities[i][0]);
                lastEnd = activities[i][2];
            }
        }

        System.out.println("max act = " + maxAct);
        for (int i = 0; i < ans.size(); i++) {
            System.out.print("A" + ans.get(i) + " ");
        }
        System.out.println();
    }
}
