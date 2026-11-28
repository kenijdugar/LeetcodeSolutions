// LeetCode 876 - Middle of the Linked List (Easy)
// Idea: slow/fast pointers. When fast reaches the end, slow is at the middle
// (for an even length it returns the second middle node).
// Time: O(n)  Space: O(1)
public class MiddleOfTheLinkedList {
    public ListNode middleNode(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static void main(String[] args) {
        MiddleOfTheLinkedList sol = new MiddleOfTheLinkedList();
        System.out.println(sol.middleNode(ListNode.of(1, 2, 3, 4, 5)));    // 3 -> 4 -> 5
        System.out.println(sol.middleNode(ListNode.of(1, 2, 3, 4, 5, 6))); // 4 -> 5 -> 6
    }
}
