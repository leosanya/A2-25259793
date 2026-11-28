import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Keeps the park's attractions and reports cross-attraction statistics.
 */
public class Park {
    private HashMap<Integer, Attraction> attractions = new HashMap<Integer, Attraction>();

    /**
     * Registers an attraction under its ID.
     *
     * @param a the attraction to register
     */
    public void registerAttraction(Attraction a) {
        attractions.put(a.getId(), a);
        System.out.println("Park: registered attraction " + a.getId() + " - " + a.getName());
    }

    /**
     * Looks up an attraction by ID.
     *
     * @param id the attraction ID
     * @return the matching attraction, or null when none is registered
     */
    public Attraction getAttractionById(int id) {
        Attraction a = attractions.get(id);
        if (a == null) {
            System.out.println("Park: no attraction found with ID " + id);
        }
        return a;
    }

    /**
     * Returns the number of visits recorded at an attraction, including repeats.
     *
     * @param id the attraction ID
     * @return the recorded visit count, or 0 when the ID is unknown
     */
    public int getSeatsServed(int id) {
        Attraction a = getAttractionById(id);
        if (a == null) {
            return 0;
        }
        return a.getVisitCount();
    }

    /** @return the number of distinct visitors across all attractions */
    public int getDistinctVisitorCount() {
        HashSet<Visitor> unique = new HashSet<Visitor>();
        for (Attraction a : attractions.values()) {
            unique.addAll(a.getVisitHistory());
        }
        return unique.size();
    }

    /** @return a read-only view of all registered attractions */
    public Collection<Attraction> getAllAttractions() {
        return Collections.unmodifiableCollection(attractions.values());
    }

    /**
     * Runs every registered attraction at the same time and waits for all of
     * them to finish. A fixed pool is used because a cached pool has no upper
     * limit and could exhaust memory under heavy load.
     *
     * @throws InterruptedException if the waiting thread is interrupted
     */
    public void startRace() throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(attractions.size());
        for (Attraction a : attractions.values()) {
            pool.submit(a);
        }
        pool.shutdown();
        pool.awaitTermination(60, TimeUnit.SECONDS);
    }

    /**
     * Builds a complete park from restored attractions, or nothing at all.
     *
     * @param attractions attractions already restored from storage
     * @return a park holding all of them
     */
    public static Park restore(Collection<Attraction> attractions) {
        if (attractions == null) {
            throw new IllegalArgumentException("attractions must not be null");
        }
        Park park = new Park();
        for (Attraction a : attractions) {
            if (a == null || a.getId() <= 0) {
                throw new IllegalArgumentException("attraction has an invalid ID");
            }
            park.attractions.put(a.getId(), a);
        }
        return park;
    }
}
