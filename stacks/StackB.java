package stacks;

import java.util.ArrayList;

public class StackB {
    // for LL
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static class Stack {
        static Node head = null;

        public static boolean isEmpty() {
            return head == null;
        }

        // push
        public static void push(int data) {
            Node newNode = new Node(data);

            if (isEmpty()) {
                head = newNode;
                return;
            }

            newNode.next = head;
            head = newNode;
        }

        // pop
        public static int pop() {
            if (isEmpty()) {
                return -1;
            }
            int top = head.data;
            head = head.next;
            return top;
        }

        // peek
        public static int peek() {
            if (isEmpty()) {
                return -1;
            }
            return head.data;
        }
    }

    // for arraylist

    /*
     * static class Stack {
     * static ArrayList<Integer> list = new ArrayList<>();
     * 
     * public static boolean isEmpty() {
     * return list.size() == 0;
     * }
     * 
     * public static void push(int data) {
     * list.add(data);
     * }
     * 
     * public static int pop() {
     * if (isEmpty()) {
     * System.out.println("Stack is empty");
     * return -1;
     * }
     * return list.remove(list.size() - 1);
     * }
     * 
     * public static int peek() {
     * if (isEmpty()) {
     * System.out.println("Stack is empty");
     * return -1;
     * }
     * return list.get(list.size() - 1);
     * }
     * }
     */

    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(10);
        s.push(20);
        s.push(30);

        while (!Stack.isEmpty()) {
            System.out.println(Stack.pop());
        }
    }
}
