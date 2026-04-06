import java.util.Comparator;
import java.util.Objects;

class SpacePersonComparator implements Comparator<Person> {

    @Override
    public int compare(Person o1, Person o2) {
        int o1SCount = 0;
        int o2SCount = 0;
        char[] o1CharArray = o1.getName().toLowerCase().toCharArray();
        char[] o2CharArray = o2.getName().toLowerCase().toCharArray();
        for (char e : o1CharArray) {
            if (e == 's') {
                o1SCount++;
            }
        }
        for (char i : o2CharArray) {
            if (i == 's') {
                o2SCount++;
            }
        }

        if (o1.getExperience() == o2.getExperience()) {
            if (o1SCount == o2SCount) {
                if (o1.getName().length() == o2.getName().length()) {
                    return 0;
                } else if (o1.getName().length() > o2.getName().length()) {
                    return 1;
                } else return -1;
            } else if (o1SCount > o2SCount) {
                return -1;
            } else return 1;
        } else if (o1.getExperience() > o2.getExperience()) {
            return -1;
        } else return 1;
    }
}
