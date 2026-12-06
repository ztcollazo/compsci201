import java.util.*;

public class SyllableSorting {
    private class Syllables implements Comparable<Syllables> {
        List<String> syllables;
        List<String> word;

        public Syllables(String word, List<String> syllables) {
            this.word = List.copyOf(syllables);
            this.syllables = syllables;
            Collections.sort(this.syllables);
        }

        public String getWord() {
            return String.join("", word);
        }

        @Override
        public int compareTo(SyllableSorting.Syllables arg0) {
            int id = 0;

            while (id < syllables.size() && id < arg0.syllables.size()) {
                int comp = syllables.get(id).compareTo(arg0.syllables.get(id));
                if (comp != 0) return comp;

                id++;
            }

            if (id < syllables.size()) return 1;
            if (id < arg0.syllables.size()) return -1;

            id = 0;

            while (id < word.size() && id < arg0.word.size()) {
                int comp = word.get(id).compareTo(arg0.word.get(id));
                if (comp != 0) return comp;

                id++;
            }

            return 0;
        }

        @Override
        public String toString() {
            return String.join("", word);
        }
    }

    public String[] sortWords(String[] words) {
        ArrayList<Syllables> list = new ArrayList<>();

        for (String word : words) {
            list.add(new Syllables(word, Arrays.asList(word.split("(?i)(?<=([aeiou]{1,50}))(?=[^aeiou].*[aeiou])"))));
        }

        return list.stream().sorted().map(Syllables::getWord).toArray(String[]::new);
    }

    public static void main(String[] args) {
        SyllableSorting sorting = new SyllableSorting();
        System.out.println(Arrays.toString(sorting.sortWords(new String[]{"gagaa", "gaaga"})));
    }
}