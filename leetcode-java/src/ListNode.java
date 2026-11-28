public class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }


    static ListNode of(int... vals) {
        ListNode dummy = new ListNode(0), cur = dummy;
        for (int v : vals) {
            cur.next = new ListNode(v);
            cur = cur.next;
        }
        return dummy.next;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        ListNode cur = this;
        while (cur != null) {
            sb.append(cur.val);
            if (cur.next != null) sb.append(" -> ");
            cur = cur.next;
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        ListNode list = ListNode.of(1, 2, 3, 4);
        System.out.println(list); // 1 -> 2 -> 3 -> 4
    }
}