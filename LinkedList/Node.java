package LinkedList;

import java.util.LinkedList;

public class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }

    public static Node head;
    public static Node tail;
    public static int size;

    // methods for operating in ll

    public void addFirst(int data) {
        // step1 = create new node
        Node newNode = new Node(data);
        size++;
        // base case
        if (head == null) {
            head = tail = newNode;
            return;
        }

        // step 2 - newNode next = head
        newNode.next = head; // Link

        // step3 - head = newNode
        head = newNode;
    }

    public void addLast(int data) {
        // step1 = create new node
        Node newNode = new Node(data);
        size++;
        // base case
        if (head == null) {
            head = tail = newNode;
            return;
        }
        // step 2 - tailnext change krna to new node
        tail.next = newNode;
        // step 3 tail ko new node bana kr tail ki position uypdate krni
        tail = newNode;
    }

    public void print() { // O(n)
        if (head == null) {
            System.out.println("LL is empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public void addMiddle(int idx, int data) {// O(n)
        if (idx == 0) {
            addFirst(data);
            return;
        }

        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;

        while (i < idx - 1) {
            temp = temp.next;
            i++;
        }

        // i = idx-1 , temp-> prev
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // remove operation

    public int removeFirst() {
        // special cases
        if (size == 0) {
            System.out.println("LLis empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) { // change both head and tail
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }

        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    public int removeLast() {
        // special cases
        if (size == 0) {
            System.out.println("LLis empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) { // change both head and tail
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }

        // prev : i = size-2
        Node prev = head;
        for (int i = 0; i < size - 2; i++) {
            prev = prev.next;
        }
        int val = prev.next.data; // tail.data;
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }

    // iterative search
    public int itrSearch(int key) { // O(n)
        Node temp = head;
        int i = 0;

        while (temp != null) {
            if (temp.data == key) { // key found
                return i;
            }
            temp = temp.next;
            i++;
        }

        // key not found
        return -1;

    }

    // recursive search with helper fnc

    public int helper(Node head, int key) {
        if (head == null) {
            return -1;
        }

        if (head.data == key) {
            return 0;
        }

        int idx = helper(head.next, key);
        if (idx == -1) {
            return -1;
        }
        return idx + 1; // yeh add isiliye kiya kyuki hamesha agle index pr element milega origranl pr
                        // toh me hu hi
    }

    public int recSearch(int key) {
        return helper(head, key);
    }

    // reverse a linked list using iterative approah
    // yaad krne ka tarika 3 variable 4 steps
    // 3 pillar imagine krne hai mind me prev curr next and then visualise
    public void reverse() { // 0(n)
        Node prev = null;
        Node curr = tail = head;
        Node next; // initailise this inside the loop

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    // find and remove nth node from the end we will do it with iterative approach
    public void deleteNthfromEnd(int n) {
        // calculate size
        int sz = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            sz++;
        }
        if (n == sz) {// remove first operation
            head = head.next;
            return;
        }

        // sz-n
        int i = 1;
        int iToFind = sz - n;
        Node prev = head;
        while (i < iToFind) {
            prev = prev.next;
            i++;
        }

        prev.next = prev.next.next;
        return;
    }

    // to check if linked list is pallindrome or not
    // slow fast approach
    public Node findMid(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;// +1
            fast = fast.next.next;// +2
        }
        return slow;
    }

    public boolean checkPallindrome() {
        if (head == null || head.next != null) {
            return true;
        }
        // step 1 - find mid
        Node midNode = findMid(head);
        // step 2 - reverse 2nd half
        Node prev = null;
        Node curr = midNode;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // initialise first and the last element now with left and right
        Node right = prev;
        Node left = head;

        // step3 - check left half & right half
        while (right != null) {
            if (left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }

    // to check if a cycle exist in the linkedlist
    public boolean isCyclel() {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;// 1
            fast = fast.next.next;// +2
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    public static void removeCycle() {
        // detect cycle
        Node slow = head;
        Node fast = head;
        boolean cycle = false;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow) {
                cycle = true;
                break;
            }
        }
        if (cycle == false) {
            return;
        }

        // find the meeting point
        slow = head;
        Node prev = null;// last node
        while (slow != fast) {
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }

        // remove the cycle -> last.next = null
        prev.next = null;
    }

    // MERGE sort in linked list

    public Node getMid(Node head) {
        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow; // mid point
    }

    public Node merge(Node head1, Node head2) {
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;

        while (head1 != null && head2 != null) {
            if (head1.data <= head2.data) {
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            } else {
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }

        while (head1 != null) {
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }

        while (head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }

        return mergedLL.next;

    }

    public Node mergeSort(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        // find mid
        Node mid = getMid(head);
        // left & right MS
        Node rightHead = mid.next;
        mid.next = null;
        Node newLeft = mergeSort(head);
        Node newRight = mergeSort(rightHead);

        // megre
        return merge(newLeft, newRight);
    }

    // zIGzAG MOTION
    public void zigZag() {
        // find mid
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }
        Node mid = slow;

        // reverse 2nd half
        Node curr = mid.next;
        mid.next = null;
        Node prev = null;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node left = head;
        Node right = prev;
        Node nextL, nextR;

        // alt merge - zig zag merge
        while (left != null && right != null) {
            nextL = left.next;
            left.next = right;
            nextR = right.next;
            right.next = nextL;

            left = nextL;
            right = nextR;
        }

    }

    public static void main(String[] args) {
        // LinkedList ll = new LinkedList<>(); // if i am using this theni am using java
        // defined rule
        // in that there in no itr search me agar fnc apne use kr rha hu toh mujhe ll
        // bhi apni use krni hai ....
        Node ll = new Node(0);
        ll.addFirst(1);
        ll.addFirst(2);

        // for iterative search agar idhr me java vali use kryunga toh error ayega
        System.out.println(ll.itrSearch(2));
        System.out.println(ll.recSearch(2));
        ll.reverse();
    }
}
