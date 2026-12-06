public class Totality {
    public int sum(int[] a, String stype) {
        int inc = 2;
        int start = 0;
        int total = 0;
        if (stype.equals("odd")) {
            start = 1;
        } else if (stype.equals("all")) {
            inc = 1;
        }
        
        for (int i = start; i < a.length; i += inc) {
            total += a[i];
        }

        return total;
    }
}