import java.util.List;

/**
 * Reports every problem found while loading a park from storage.
 */
public class ParkLoadException extends Exception {
    private static final long serialVersionUID = 1L;
    private List<String> problems;

    /**
     * Creates an exception carrying all load problems.
     *
     * @param problems one message per malformed or unreadable record
     */
    public ParkLoadException(List<String> problems) {
        super("park load failed with " + problems.size() + " problem(s)");
        this.problems = problems;
    }

    /** @return all problems found during the load */
    public List<String> getProblems() {
        return problems;
    }
}
