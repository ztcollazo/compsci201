import java.io.*;
import java.util.*;

/**
 * @author Zachary Collazo
 * @date Spring 2026, Compsci 201
 * 
 * Find related words via cosine similarity
 * of associated word vectors
 */

public class FindSimilarities {
    HashMap<String, double[]> words;

    public FindSimilarities(){
        words = new HashMap<>();
    }

    /**
     * Find n words that are the closet/semantically similar to key
     * @param key is the word used for similarity search
     * @param n is number of words returned
     * @return top n WordDouble values (string and cosine similarity) ordered
     * by closeness (closest first in returned list)
     */
    public List<WordDouble> getSimilar(String key, int n) {
        if (!words.containsKey(key)) return Collections.emptyList();
        PriorityQueue<WordDouble> pq = new PriorityQueue<>(n, Comparator.<WordDouble, Double>comparing((a) -> a.measure));

        for (String word : words.keySet()) {
            if (word.compareTo(key) == 0) continue;
            double distance = VectorUtils.cosineSimilarity(words.get(key), words.get(word));
            pq.add(WordDouble.of(word, distance));
            if (pq.size() > n) {
                pq.remove();
            }
        }

        ArrayList<WordDouble> results = new ArrayList<>();
        while (!pq.isEmpty()) {
            results.addFirst(pq.remove());
        }

        return results;
    }
    
    /**
     * Read the fileName which is in csv format, first value on a line
     * is a String, next N values are the vector for this word. Every line
     * in the file will be formatted with a String and then N values, all
     * comma separated.
     * 
     * Store values read in instance variables to make calling
     * getSimilar possible.
     * 
     * @param fileName contains properly formatted data
     * @throws IOException if file cannot be read
     */
    public void read(String fileName) throws IOException {
        File file = new File(fileName);
        Scanner scanner = new Scanner(file);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] values = line.split(",");
            words.put(values[0], Arrays.asList(values).subList(1, values.length).stream().mapToDouble(a -> Double.parseDouble(a)).toArray());
        }

        scanner.close();
    }

    public static void main(String[] args) throws IOException {
        FindSimilarities rpp = new FindSimilarities();
        String fname = "data/w2vemo.csv";
        rpp.read(fname);
        List<WordDouble> list = rpp.getSimilar("worried", 3);
        System.out.println(list);
    }
}
