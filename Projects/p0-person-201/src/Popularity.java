import java.util.*;

public class Popularity {
    public static void main(String[] args) throws Exception {
        Person201[] people = PeopleDownloader.loadData(PeopleDownloader.URL);
        HashMap<String, Integer> eateries = new HashMap<>();

        for (Person201 person : people) {
            eateries.put(person.eatery(), eateries.getOrDefault(person.eatery(), 0) + 1);
        }

        eateries.entrySet().stream().sorted(Collections.reverseOrder(Map.Entry.comparingByValue())).forEachOrdered((Map.Entry<String, Integer> e) -> System.out.printf("%s: %d\n", e.getKey(), e.getValue()));
    }
}
