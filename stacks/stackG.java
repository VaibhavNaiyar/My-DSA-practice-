package stacks;

import java.util.*;

public class stackG {

    public static void main(String[] args) {
        int arr[] = { 6, 8, 0, 1, 3 };
        Stack<Integer> s = new Stack<>();
        int nxtGreater[] = new int[arr.length];

        for (int i = arr.length - 1; i >= 0; i--) { // yeh next greater from right hai agar left krna hoga toh bs loop
                                                    // ulta kr dena hai

            // 1 while loop
            while (!s.isEmpty() && arr[s.peek()] <= arr[i]) { // smaller elemts ke liye idhar s.peek ki condition
                                                              // reverse kr deni hai
                s.pop();
            }

            // check if else
            if (s.isEmpty()) {
                nxtGreater[i] = -1;
            } else {
                nxtGreater[i] = arr[s.peek()];
            }
            // push in stack
            s.push(i);// stack me index push kr rhe hai or array me elements
        }

        for (int i = 0; i < nxtGreater.length; i++) {
            System.out.print(nxtGreater[i] + " ");
        }
        System.out.println();
    }
}