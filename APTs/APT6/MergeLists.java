public class MergeLists {
    public ListNode weave (ListNode a, ListNode b) {
        if (a == null) return null;
        ListNode temp = a.next;
        a.next = b;
        b.next = weave(temp, b.next);
        return a;
    }
}