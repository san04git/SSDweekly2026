import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class NameManager {

    /** Stores the list of names. */
    private List<String> names = new ArrayList<String>();

   
    public void addName(String name) {
        names.add(name);
    }

    public void printNames() {
        for (String name : names) {
            System.out.println(name);
        }
    }

    public void removeLongNames() {
        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) {
            String currentName = iterator.next();
            if (currentName.length() > 15) {
                iterator.remove();
            }
        }
    }
}
