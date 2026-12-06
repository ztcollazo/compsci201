import java.io.IOException;
import java.util.*;


/**
 *
 * @author Zachary Collazo
 * @version 1.0
 */


public class SimpleMarkovModel extends BaseMarkovModel  {

    public SimpleMarkovModel(int size){
        super(size);
    }

    public SimpleMarkovModel(){
        this(3);
    }

    @Override
    protected List<String> getFollows(List<String> context) {
        ArrayList<String> follows = new ArrayList<>();

        for(int start=0; start <= myWordSequence.size()-myModelSize; start += 1){
            if (myWordSequence.subList(start, start + myModelSize).equals(context)) {
                follows.add(myWordSequence.get(start + myModelSize));
            }
        }

        return follows;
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
