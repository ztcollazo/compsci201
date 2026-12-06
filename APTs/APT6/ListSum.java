public class ListSum {
    public int sum(ListNode list, int thresh) {
        if (list == null) return 0;
        return list.info > thresh ? list.info + sum(list.next, thresh) : sum(list.next, thresh);
    }
}