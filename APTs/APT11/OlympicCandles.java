import java.util.*;

public class OlympicCandles{
    public int numberOfNights(int[] candles){
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());

        for (int candle : candles) pq.add(candle);

        int night = 1;
        while (pq.size() >= night) {
            ArrayList<Integer> toAdd = new ArrayList<>();
            for (int i = 0; i < night; i++) {
                int val = pq.remove();
                val -= 1;
                if (val > 0) toAdd.add(val);
            }

            night++;
            pq.addAll(toAdd);
        }

        return night - 1;
    }
}