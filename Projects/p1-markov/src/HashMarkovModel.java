import java.io.IOException;
import java.util.*;


/**
 *
 * @author Zachary Collazo
 * @version 1.0
 */


public class HashMarkovModel extends BaseMarkovModel  {
    private final HashMap<List<String>, List<String>> contexts = new HashMap<>();

    public HashMarkovModel(int size){
        super(size);
    }

    public HashMarkovModel(){
        this(3);
    }

    @Override
    public void processTraining() {
        for(int start=0; start < myWordSequence.size()-myModelSize; start += 1){
            List<String> context = myWordSequence.subList(start, start + myModelSize);
            if (!contexts.containsKey(context)) {
                contexts.put(context, new ArrayList<>());
            }

            contexts.get(context).add(myWordSequence.get(start + myModelSize));
        }
    }

    @Override
    protected List<String> getFollows(List<String> context) {
        return contexts.getOrDefault(context, Collections.emptyList());
    }

    public static void main(String[] args) throws IOException {
        SimpleMarkovModel mm = new SimpleMarkovModel(2);
        String dirName = "data/shakespeare";

        int size = 500;
        mm.trainDirectory(dirName);
        System.out.printf("seq size: %d\n",mm.getSequence().size());
        String text = mm.generate(size);

        System.out.printf("size of generated text = %d\n",text.length());
        System.out.printf("# different contexts possible = %d\n",mm.differentContexts());
    }
}
