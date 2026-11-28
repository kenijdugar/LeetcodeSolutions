// LeetCode 141 - Linked List Cycle (Easy)
// Idea: Floyd's tortoise & hare. Slow moves 1 step, fast moves 2; they meet only if there is a cycle.
// Time: O(n)  Space: O(1)
public class LinkedListCycle {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        LinkedListCycle sol = new LinkedListCycle();

        ListNode noCycle = ListNode.of(1, 2, 3, 4);
        System.out.println(sol.hasCycle(noCycle)); // false

        ListNode withCycle = ListNode.of(3, 2, 0, -4);
        ListNode tail = withCycle;
        while (tail.next != null) tail = tail.next;
        tail.next = withCycle.next;                // tail connects back to node with value 2
        System.out.println(sol.hasCycle(withCycle)); // true
    }
}
