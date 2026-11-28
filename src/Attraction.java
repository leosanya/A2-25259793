import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Queue;

/**
 * Stores the machinery shared by every attraction in the park.
 */
public abstract class Attraction implements Runnable {
    private int id;
    private String name;
    private int maxVisitorsPerCycle;
    private int cyclesRun;
    private Staff operator;
    private Queue<Visitor> waitingLine = new ArrayDeque<Visitor>();
    private ArrayList<Visitor> visitHistory = new ArrayList<Visitor>();
    private ParkWideTally tally;
    private int cyclesToRun;

    /**
     * Creates an attraction with its shared details.
     *
     * @param id numeric attraction identifier
     * @param name attraction name
     * @param maxVisitorsPerCycle maximum visitors served in one cycle
     */
    protected Attraction(int id, String name, int maxVisitorsPerCycle) {
        if (id <= 0) {
            throw new IllegalArgumentException("id must be positive");
        }
        this.name = Objects.requireNonNull(name, "name");
        if (name.trim().length() == 0) {
            throw new IllegalArgumentException("name must not be blank");
        }
        if (maxVisitorsPerCycle <= 0) {
            throw new IllegalArgumentException("maxVisitorsPerCycle must be positive");
        }
        this.id = id;
        this.maxVisitorsPerCycle = maxVisitorsPerCycle;
        this.cyclesRun = 0;
        this.operator = null;
    }

    /** @return the numeric identifier */
    public int getId() {
        return id;
    }

    /**
     * Restores the number of cycles run from storage.
     *
     * @param cyclesRun the saved cycle count
     */
    public void restoreCounters(int cyclesRun) {
        this.cyclesRun = cyclesRun;
    }

    /** @return a read-only view of visitors still waiting in the line */
    public List<Visitor> getWaitingLine() {
        return Collections.unmodifiableList(new ArrayList<Visitor>(waitingLine));
    }

    /** @return the attraction's name */
    public String getName() {
        return name;
    }

    /** @return the maximum number of visitors served per cycle */
    public int getMaxVisitorsPerCycle() {
        return maxVisitorsPerCycle;
    }

    /** @return the number of cycles run so far */
    public int getCyclesRun() {
        return cyclesRun;
    }

    /** @return the staff member running this attraction, or null if none */
    public Staff getOperator() {
        return operator;
    }

    /**
     * Assigns a staff member to run this attraction.
     *
     * @param s the staff member to assign
     */
    public void assignOperator(Staff s) {
        this.operator = s;
        System.out.println(name + " assigned operator: " + s.getName());
    }

    /** Removes the currently assigned operator. */
    public void removeOperator() {
        this.operator = null;
        System.out.println(name + " operator removed");
    }

    /** @return true when at least one visitor is waiting in the line */
    public boolean hasWaitingVisitors() {
        return !waitingLine.isEmpty();
    }

    /**
     * Adds a visitor to the back of the waiting line.
     *
     * @param v the visitor joining the line
     */
    public void joinQueue(Visitor v) {
        waitingLine.offer(v);
        System.out.println(name + ": " + v.getName() + " joined the queue"
                + " (" + waitingLine.size() + " waiting)");
    }

    /**
     * Serves the visitor at the front of the waiting line.
     *
     * @return the visitor served, or null when nobody is waiting
     */
    public Visitor serveNextVisitor() {
        Visitor next = waitingLine.poll();
        if (next == null) {
            System.out.println(name + ": no visitors waiting");
            return null;
        }
        System.out.println(name + ": now serving " + next.getName());
        return next;
    }

    /** Prints every visitor in the waiting line, in arrival order. */
    public void displayWaitingLine() {
        if (waitingLine.isEmpty()) {
            System.out.println(name + ": waiting line is empty");
            return;
        }
        System.out.println(name + ": waiting line (" + waitingLine.size() + ")");
        Iterator<Visitor> it = waitingLine.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    /**
     * Records a visit, keeping repeated visits by the same visitor.
     *
     * @param v the visitor who visited
     */
    public void recordVisit(Visitor v) {
        visitHistory.add(v);
        System.out.println(name + ": recorded visit by " + v.getName());
    }

    /**
     * Checks whether this visitor appears in the visit history.
     *
     * @param v the visitor to look for
     * @return true when a matching visitor has visited
     */
    public boolean hasVisited(Visitor v) {
        return visitHistory.contains(v);
    }

    /** @return the total number of recorded visits, including repeats */
    public int getVisitCount() {
        return visitHistory.size();
    }

    /**
     * Returns a read-only view of the visit history.
     *
     * @return an unmodifiable view of the visits recorded so far
     */
    public List<Visitor> getVisitHistory() {
        return Collections.unmodifiableList(visitHistory);
    }

    /** Prints every recorded visit in the order it happened. */
    public void displayHistory() {
        if (visitHistory.isEmpty()) {
            System.out.println(name + ": no visits recorded");
            return;
        }
        System.out.println(name + ": visit history (" + visitHistory.size() + ")");
        Iterator<Visitor> it = visitHistory.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    /** Prints a copy of the history ordered by the visitors' natural order. */
    public void displayHistoryByAge() {
        if (visitHistory.isEmpty()) {
            System.out.println(name + ": no visits recorded");
            return;
        }
        ArrayList<Visitor> copy = new ArrayList<Visitor>(visitHistory);
        Collections.sort(copy);
        System.out.println(name + ": visit history by age");
        Iterator<Visitor> it = copy.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    /** Prints a copy of the history ordered by name, then by ID. */
    public void displayHistoryByNameThenId() {
        if (visitHistory.isEmpty()) {
            System.out.println(name + ": no visits recorded");
            return;
        }
        ArrayList<Visitor> copy = new ArrayList<Visitor>(visitHistory);
        copy.sort(new VisitorNameIdComparator());
        System.out.println(name + ": visit history by name, then ID");
        Iterator<Visitor> it = copy.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    /**
     * Sets the shared park-wide tally that receives this attraction's served counts.
     *
     * @param tally the shared tally, or null when no tally is in use
     */
    public void setTally(ParkWideTally tally) {
        this.tally = tally;
    }

    /**
     * Sets how many cycles this attraction runs when used as a worker thread.
     *
     * @param cyclesToRun number of cycles to run
     */
    public void setCyclesToRun(int cyclesToRun) {
        this.cyclesToRun = cyclesToRun;
    }

    /** Runs the configured number of cycles on the current thread. */
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + ": " + name + " starting");
        for (int i = 0; i < cyclesToRun; i++) {
            runCycle();
            // Give other attraction threads a chance between cycles so their
            // logs interleave visibly; this does not change the work done.
            Thread.yield();
        }
        System.out.println(Thread.currentThread().getName() + ": " + name + " finished");
    }

    /**
     * Hook method: each attraction decides for itself whether it may run a cycle.
     *
     * @return true when a cycle may run
     */
    public abstract boolean canRunCycle();

    /**
     * Explains why this attraction cannot currently run a cycle.
     *
     * @return the reason a cycle is refused
     */
    public abstract String getRefusalReason();

    /**
     * Runs one cycle: check, serve, record and count.
     */
    public void runCycle() {
        if (!canRunCycle()) {
            System.out.println(name + ": cannot run - " + getRefusalReason());
            return;
        }
        int served = 0;
        for (int i = 0; i < maxVisitorsPerCycle && hasWaitingVisitors(); i++) {
            Visitor v = serveNextVisitor();
            recordVisit(v);
            served++;
        }
        cyclesRun++;
        System.out.println(name + ": completed cycle " + cyclesRun
                + ", served " + served + " visitors");
        if (tally != null) {
            tally.add(served);
        }
    }

    /**
     * Returns all shared attraction details in readable form.
     *
     * @return attraction details
     */
    @Override
    public String toString() {
        return "Attraction | ID: " + id + " | Name: " + name
                + " | Max visitors per cycle: " + maxVisitorsPerCycle
                + " | Cycles run: " + cyclesRun
                + " | Operator: " + (operator == null ? "none" : operator.getName());
    }
}
