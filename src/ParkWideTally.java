/**
 * A park-wide count of visitors served by every attraction.
 */
public class ParkWideTally {
    private int totalServed;

    /**
     * Adds the number of visitors served in one cycle to the running total.
     * Synchronized because += is a read-modify-write sequence that would
     * lose updates if two attraction threads ran it at the same time.
     *
     * @param n number of visitors served in a cycle
     */
    public synchronized void add(int n) {
        totalServed += n;
    }

    /** @return the total number of visitors served across the park */
    public synchronized int getTotal() {
        return totalServed;
    }
}
