import java.util.*;

public class HashListAutocomplete implements Autocompletor {
    private static final int MAX_PREFIX = 10;
    private Map<String, List<Term>> myMap = new HashMap<>();
    private int mySize = 0;

    public HashListAutocomplete(String[] terms, double[] weights) {
        if (terms == null || weights == null) throw new NullPointerException();
        initialize(terms, weights);
    }

    @Override
    public List<Term> topMatches(String prefix, int k) {
        List<Term> list = myMap.getOrDefault(prefix, Collections.emptyList());
        return list.subList(0, Math.min(k, list.size()));
    }

    @Override
    public void initialize(String[] terms, double[] weights) {
        if (terms.length != weights.length) throw new IllegalArgumentException();
        myMap.clear();
        for (int i = 0; i < terms.length; i++) {
            Term term = new Term(terms[i], weights[i]);
            mySize += BYTES_PER_CHAR * terms[i].length() + BYTES_PER_DOUBLE;
            for (int j = 0; j <= Math.min(terms[i].length(), MAX_PREFIX); j++) {
                String prefix = terms[i].substring(0, j);
                if (!myMap.containsKey(prefix)) {
                    myMap.put(prefix, new ArrayList<>());
                    mySize += j * BYTES_PER_CHAR;
                }
                myMap.get(prefix).add(term);
            }
        }
        
        for (List<Term> list : myMap.values()) {
            Collections.sort(list, Comparator.comparing(Term::getWeight).reversed());
        }
    }

    @Override
    public int sizeInBytes() {
        return mySize;
    }  
}

