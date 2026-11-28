import java.util.Objects;

/**
 * Stores information about a visitor to the park.
 */
public class Visitor implements Comparable<Visitor> {
    private int id;
    private String name;
    private int age;
    private String membership;

    /**
     * Creates a visitor with the given details.
     *
     * @param id numeric visitor identifier
     * @param name visitor's name
     * @param age visitor's age
     * @param membership the visitor's membership level
     */
    public Visitor(int id, String name, int age, String membership) {
        if (id <= 0) {
            throw new IllegalArgumentException("id must be positive");
        }
        this.name = Objects.requireNonNull(name, "name");
        if (name.trim().length() == 0) {
            throw new IllegalArgumentException("name must not be blank");
        }
        if (age < 0) {
            throw new IllegalArgumentException("age must not be negative");
        }
        this.membership = Objects.requireNonNull(membership, "membership");
        this.id = id;
        this.age = age;
    }

    /** Creates a visitor with sensible default details. */
    public Visitor() {
        this(1, "Guest", 0, "Standard");
    }

    /** @return the numeric identifier */
    public int getId() {
        return id;
    }

    /** @return the visitor's name */
    public String getName() {
        return name;
    }

    /** @return the visitor's age */
    public int getAge() {
        return age;
    }

    /** @return the visitor's membership level */
    public String getMembership() {
        return membership;
    }

    /**
     * Returns all visitor details in readable form.
     *
     * @return visitor details
     */
    @Override
    public String toString() {
        return "Visitor | ID: " + id + " | Name: " + name
                + " | Age: " + age + " | Membership: " + membership;
    }

    /**
     * Visitors are considered equal when their IDs match.
     *
     * @param object object being compared
     * @return true when the other visitor has the same ID
     */
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Visitor)) {
            return false;
        }
        Visitor other = (Visitor) object;
        return id == other.id;
    }

    /** @return a hash code based on the visitor ID */
    @Override
    public int hashCode() {
        return id;
    }

    /**
     * Orders visitors by age, then by ID when ages are equal.
     *
     * @param other visitor to compare against
     * @return a negative value, zero, or a positive value
     */
    @Override
    public int compareTo(Visitor other) {
        int byAge = Integer.compare(this.age, other.age);
        if (byAge != 0) {
            return byAge;
        }
        return Integer.compare(this.id, other.id);
    }
}
