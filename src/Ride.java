/**
 * A mechanically operated attraction that staff must inspect before use.
 */
public class Ride extends Attraction implements Inspectable {
    private boolean closed;
    private String lastInspection;

    /**
     * Creates a ride.
     *
     * @param id numeric ride identifier
     * @param name ride name
     * @param maxVisitorsPerCycle maximum riders served in one cycle
     */
    public Ride(int id, String name, int maxVisitorsPerCycle) {
        super(id, name, maxVisitorsPerCycle);
        this.closed = false;
        this.lastInspection = "none";
    }

    @Override
    public boolean canRunCycle() {
        return getOperator() != null && hasWaitingVisitors() && !closed;
    }

    @Override
    public String getRefusalReason() {
        if (getOperator() == null) {
            return "no operator";
        }
        if (!hasWaitingVisitors()) {
            return "no visitors waiting";
        }
        if (closed) {
            return "closed for inspection";
        }
        return "";
    }

    @Override
    public void closeForInspection() {
        this.closed = true;
        System.out.println("Ride " + getId() + " closed for inspection");
    }

    @Override
    public void reopenAfterInspection() {
        this.closed = false;
        System.out.println("Ride " + getId() + " reopened after inspection");
    }

    @Override
    public void recordInspectionResult(String outcome) {
        this.lastInspection = outcome;
        System.out.println("Ride " + getId() + " inspection result recorded: " + outcome);
    }

    @Override
    public String getInspectionStatus() {
        return "Ride " + getId() + " inspection | closed: " + closed
                + " | last result: " + lastInspection;
    }

    @Override
    public boolean isClosed() {
        return closed;
    }

    /**
     * Restores the inspection state from storage.
     *
     * @param closed whether the ride was closed for inspection
     * @param lastInspection the last recorded inspection outcome
     */
    public void restoreInspection(boolean closed, String lastInspection) {
        this.closed = closed;
        this.lastInspection = lastInspection;
    }

    /** @return the last recorded inspection outcome */
    public String getLastInspection() {
        return lastInspection;
    }

    /**
     * Returns the ride's details including inspection state.
     *
     * @return ride details
     */
    @Override
    public String toString() {
        return super.toString() + " | Closed: " + closed
                + " | Last inspection: " + lastInspection;
    }
}
