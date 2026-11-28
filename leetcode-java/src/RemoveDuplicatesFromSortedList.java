// LeetCode 83 - Remove Duplicates from Sorted List (Easy)
// Idea: walk the list; if the next node has the same value, skip it.
// Time: O(n)  Space: O(1)
public class RemoveDuplicatesFromSortedList {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode cur = head;
        while (cur != null && cur.next != null) {
            if (cur.val == cur.next.val) cur.next = cur.next.next;
            else cur = cur.next;
        }
        return head;
    }

    public static void main(String[] args) {
        RemoveDuplicatesFromSortedList sol = new RemoveDuplicatesFromSortedList();
        System.out.println(sol.deleteDuplicates(ListNode.of(1, 1, 2)));          // 1 -> 2
        System.out.println(sol.deleteDuplicates(ListNode.of(1, 1, 2, 3, 3)));    // 1 -> 2 -> 3
    }
}
