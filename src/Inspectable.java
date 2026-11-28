/**
 * A reusable contract for anything in the park that staff can inspect.
 */
public interface Inspectable {
    /** Closes the item so that an inspection can be carried out safely. */
    void closeForInspection();

    /** Reopens the item once the inspection has been completed. */
    void reopenAfterInspection();

    /**
     * Records the outcome of the most recent inspection.
     *
     * @param outcome the result of the inspection
     */
    void recordInspectionResult(String outcome);

    /**
     * Returns the item's inspection state in readable form.
     *
     * @return inspection status
     */
    String getInspectionStatus();

    /** @return true while the item is closed for inspection */
    boolean isClosed();
}
