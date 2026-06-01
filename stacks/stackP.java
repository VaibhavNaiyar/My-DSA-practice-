package stacks;

import java.util.Stack;

public class stackP {

    public static boolean isValid(String str) { // O(n)
        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            // openeing
            if (ch == '(' || ch == '{' || ch == '[') {
                // opening
                s.push(ch);
            } else {
                // closing
                if (s.isEmpty()) {
                    return false;
                }
                if ((s.peek() == '(' && ch == ')') // ()
                        || (s.peek() == '{' && ch == '}') // {}
                        || (s.peek() == '[' && ch == ']')) { // []
                    s.pop();
                } else {
                    return false;
                }
            }
        }
        if (s.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean isDuplicate(String str) { // O(n)
        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            // opening , operator , operands

            // closing
            if (ch == ')') {
                int count = 0;
                while (s.peek() != '(') { // we can shorten the code here in this step .. we can direectly pop the
                                          // opeing pair instead of peek
                    s.pop();
                    count++;
                }
                if (count < 1) {
                    return true; // duplicate ko return
                } else {
                    s.pop(); // opening pair ko pop kr diya
                }
            } else {
                // opening
                s.push(ch);
            }
        }
        return false;
    }

    public static void maxArea(int arr[]) { // O(n)
        int maxArea = 0;
        int nsr[] = new int[arr.length];
        int nsl[] = new int[arr.length];

        // next smaller right
        Stack<Integer> s = new Stack<>();

        for (int i = arr.length - 1; i >= 0; i--) {// O(n)
            while (!s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }
            if (s.isEmpty()) {
                nsr[i] = arr.length;
            } else {
                nsr[i] = s.peek();
            }
            s.push(i);
        }

        // next smaller left
        s = new Stack<>();

        for (int i = 0; i < arr.length; i++) {// O(n)
            while (!s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }
            if (s.isEmpty()) {
                nsl[i] = -1;
            } else {
                nsl[i] = s.peek();
            }
            s.push(i);
        }

        // current area : width = j-i-1 = nsr[i] -nsl[i] -1
        for (int i = 0; i < arr.length; i++) {// O(n)
            int height = arr[i];
            int width = nsr[i] - nsl[i] - 1;
            int currArea = height * width;
            maxArea = Math.max(currArea, maxArea);
        }
        System.out.println("max area in histogram is = " + maxArea);
    }

    public static void main(String[] args) {
        // String str = "({})[]"; // true
        // System.out.println();
        // System.out.println(isValid(str));
        int arr[] = { 2, 1, 5, 6, 2, 3 }; // heights in histogram
        maxArea(arr);
    }
}
