public class CountDescents {
    public int count(ListNode list) {
        if (list == null || list.next == null) return 0;

        if (list.next.info < list.info) return 1 + count(list.next);
        return count(list.next);
    }
}