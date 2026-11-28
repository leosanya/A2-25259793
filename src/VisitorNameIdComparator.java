import java.util.Comparator;

/**
 * Orders visitors by name, then by ID when names are the same.
 */
public class VisitorNameIdComparator implements Comparator<Visitor> {
    /**
     * Compares two visitors by name, then by ID as a tie-breaker.
     *
     * @param a the first visitor
     * @param b the second visitor
     * @return a negative value, zero, or a positive value
     */
    @Override
    public int compare(Visitor a, Visitor b) {
        int byName = a.getName().compareTo(b.getName());
        if (byName != 0) {
            return byName;
        }
        return Integer.compare(a.getId(), b.getId());
    }
}
