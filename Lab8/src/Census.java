import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Maintains a list of people and provides counting and sorting operations.
 */
public class Census {
    private List<Person> people = new ArrayList<Person>();

    public void addPerson(Person person) {
        if (person != null) {
            people.add(person);
        }
    }

    public boolean removePerson(Person person) {
        return people.remove(person);
    }

    public int countPeople() {
        return people.size();
    }
    public int countMales() {
        int count = 0;
        for (Person p : people) {
            if (p.isGender()) {
                count++;
            }
        }
        return count;
    }

    public int countFemales() {
        int count = 0;
        for (Person p : people) {
            if (!p.isGender()) {
                count++;
            }
        }
        return count;
    }

   
    public void sortOnAge() {
        Collections.sort(people, new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                return Integer.compare(p1.getAge(), p2.getAge());
            }
        });
    }

    public void sortOnHeight() {
        Collections.sort(people, new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                return Integer.compare(p1.getHeight(), p2.getHeight());
            }
        });
    }

    public void sortOnGender() {
        Collections.sort(people, new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                return Boolean.compare(p1.isGender(), p2.isGender());
            }
        });
    }
    @Override
    public String toString() {
        if (people.isEmpty()) {
            return "Census is currently empty.";
        }
        StringBuilder sb = new StringBuilder();
        for (Person p : people) {
            sb.append(p.toString()).append("\n");
        }
        return sb.toString();
    }
}
