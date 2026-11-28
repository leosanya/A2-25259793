import java.util.Objects;

/**
 * Stores information about a member of the park's staff.
 */
public class Staff {
    private int id;
    private String name;
    private int age;
    private String role;

    /**
     * Creates a staff member with the given details.
     *
     * @param id numeric staff identifier
     * @param name staff member's name
     * @param age staff member's age
     * @param role the role the staff member performs
     */
    public Staff(int id, String name, int age, String role) {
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
        this.role = Objects.requireNonNull(role, "role");
        this.id = id;
        this.age = age;
    }

    /** @return the numeric identifier */
    public int getId() {
        return id;
    }

    /** @return the staff member's name */
    public String getName() {
        return name;
    }

    /** @return the staff member's age */
    public int getAge() {
        return age;
    }

    /** @return the staff member's role */
    public String getRole() {
        return role;
    }

    /**
     * Returns all staff details in readable form.
     *
     * @return staff details
     */
    @Override
    public String toString() {
        return "Staff | ID: " + id + " | Name: " + name
                + " | Age: " + age + " | Role: " + role;
    }

    /**
     * Staff members are considered equal when their IDs match.
     *
     * @param object object being compared
     * @return true when the other staff member has the same ID
     */
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Staff)) {
            return false;
        }
        Staff other = (Staff) object;
        return id == other.id;
    }

    /** @return a hash code based on the staff ID */
    @Override
    public int hashCode() {
        return id;
    }

    /**
     * Inspects any item that can be inspected, recording the outcome.
     *
     * @param item the item being inspected
     * @param outcome the result of the inspection
     */
    public void performInspection(Inspectable item, String outcome) {
        item.closeForInspection();
        item.recordInspectionResult(outcome);
        System.out.println(item.getInspectionStatus());
        item.reopenAfterInspection();
    }
}
