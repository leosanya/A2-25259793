/**
 * A stage attraction that runs a cycle even when nobody is waiting.
 */
public class Show extends Attraction {
    /**
     * Creates a show.
     *
     * @param id numeric show identifier
     * @param name show name
     * @param maxVisitorsPerCycle maximum audience served in one cycle
     */
    public Show(int id, String name, int maxVisitorsPerCycle) {
        super(id, name, maxVisitorsPerCycle);
    }

    @Override
    public boolean canRunCycle() {
        return getOperator() != null;
    }

    @Override
    public String getRefusalReason() {
        if (getOperator() == null) {
            return "no operator";
        }
        return "";
    }
}
