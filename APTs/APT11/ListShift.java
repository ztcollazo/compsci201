public class ListShift {
    public ListNode shift(ListNode start, int key) {
        if (start == null) return null;

        ListNode front = null;
        ListNode currentFront = null;
        ListNode current = start;
        ListNode prev = null;

        while (current != null) {
            if (current.info > key) {
                if (currentFront == null) {
                    front = current;
                    currentFront = front;
                } else {
                    currentFront.next = current;
                    currentFront = currentFront.next;
                }

                if (prev != null) prev.next = current.next;
                else start = current.next;

                current.next = null;

                if (prev != null) current = prev.next;
                else current = start;
            } else {
                prev = current;
                current = current.next;
            }
        }

        if (currentFront != null) currentFront.next = start;
        else front = start;

        return front;
    }
}