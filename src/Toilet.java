import java.util.Objects;

/**
 * A park facility that staff must inspect, unrelated to the attractions.
 */
public class Toilet implements Inspectable {
    private int id;
    private String location;
    private boolean closed;
    private String lastInspection;

    /**
     * Creates a toilet.
     *
     * @param id numeric facility identifier
     * @param location where the toilet is located
     */
    public Toilet(int id, String location) {
        if (id <= 0) {
            throw new IllegalArgumentException("id must be positive");
        }
        this.location = Objects.requireNonNull(location, "location");
        if (location.trim().length() == 0) {
            throw new IllegalArgumentException("location must not be blank");
        }
        this.id = id;
        this.closed = false;
        this.lastInspection = "none";
    }

    /** @return the numeric identifier */
    public int getId() {
        return id;
    }

    /** @return the toilet's location */
    public String getLocation() {
        return location;
    }

    /**
     * Returns all toilet details in readable form.
     *
     * @return toilet details
     */
    @Override
    public String toString() {
        return "Toilet | ID: " + id + " | Location: " + location
                + " | Closed: " + closed + " | Last inspection: " + lastInspection;
    }

    @Override
    public void closeForInspection() {
        this.closed = true;
        System.out.println("Toilet " + getId() + " closed for inspection");
    }

    @Override
    public void reopenAfterInspection() {
        this.closed = false;
        System.out.println("Toilet " + getId() + " reopened after inspection");
    }

    @Override
    public void recordInspectionResult(String outcome) {
        this.lastInspection = outcome;
        System.out.println("Toilet " + getId() + " inspection result recorded: " + outcome);
    }

    @Override
    public String getInspectionStatus() {
        return "Toilet " + getId() + " inspection | closed: " + closed
                + " | last result: " + lastInspection;
    }

    @Override
    public boolean isClosed() {
        return closed;
    }
}
