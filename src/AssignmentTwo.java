import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;

/** Runs a console demonstration of the theme park system. */
public class AssignmentTwo {
    /** Starts the scripted assessment demonstration. */
    public static void main(String[] args) throws InterruptedException {
        // ============ Part 1: Modelling the park's people ============
        Staff staffOne = new Staff(1001, "Alex Chen", 34, "ride operator");
        Staff staffTwo = new Staff(1002, "Mia Patel", 28, "first aid");

        System.out.println("=== Staff ===");
        System.out.println(staffOne);
        System.out.println(staffTwo);

        Visitor visitorOne = new Visitor(2001, "Taylor Brown", 30, "Gold");
        Visitor visitorTwo = new Visitor(2002, "Jordan Smith", 22, "Standard");
        Visitor visitorThree = new Visitor(2003, "Casey Nguyen", 41, "Platinum");
        Visitor visitorFour = new Visitor(2004, "Avery Wilson", 30, "Standard");
        Visitor visitorFive = new Visitor(2005, "Riley Jones", 17, "Standard");

        System.out.println("\n=== Visitors (creation order) ===");
        System.out.println(visitorOne);
        System.out.println(visitorTwo);
        System.out.println(visitorThree);
        System.out.println(visitorFour);
        System.out.println(visitorFive);

        ArrayList<Visitor> visitors = new ArrayList<Visitor>();
        visitors.add(visitorOne);
        visitors.add(visitorTwo);
        visitors.add(visitorThree);
        visitors.add(visitorFour);
        visitors.add(visitorFive);

        System.out.println("\n=== Visitors (before sorting) ===");
        for (int i = 0; i < visitors.size(); i++) {
            System.out.println(visitors.get(i));
        }

        Collections.sort(visitors);

        System.out.println("\n=== Visitors (sorted by age, then ID) ===");
        for (int i = 0; i < visitors.size(); i++) {
            System.out.println(visitors.get(i));
        }

        System.out.println("\n=== Default visitor ===");
        System.out.println(new Visitor());

        // ============ Part 2: Modelling the park's attractions ============
        Ride ride = new Ride(3001, "Roller Coaster", 24);
        Show show = new Show(4001, "Magic Show", 100);
        Toilet toilet = new Toilet(5001, "North entrance");

        ride.assignOperator(staffOne);
        show.assignOperator(staffTwo);

        System.out.println("\n=== Operator and cycle rules ===");
        System.out.println("Ride can run: " + ride.canRunCycle());
        System.out.println("Show can run: " + show.canRunCycle());

        // Brief also asks us to demonstrate removing an operator.
        ride.removeOperator();
        System.out.println("Ride can run after removal: " + ride.canRunCycle()
                + " (" + ride.getRefusalReason() + ")");
        ride.assignOperator(staffOne);

        System.out.println("\n=== Staff inspecting a ride and a toilet ===");
        staffOne.performInspection(ride, "Passed");
        staffOne.performInspection(toilet, "Cleaned");

        System.out.println("\n=== Attraction and facility details ===");
        System.out.println(ride);
        System.out.println(show);
        System.out.println(toilet);

        // ============ Part 3: Waiting queues ============
        ride.joinQueue(visitorOne);
        ride.joinQueue(visitorTwo);
        ride.joinQueue(visitorThree);
        ride.joinQueue(visitorFour);

        ride.displayWaitingLine();

        System.out.println("\n--- Serving the front visitor ---");
        ride.serveNextVisitor();
        ride.displayWaitingLine();

        System.out.println("\n--- Draining the queue ---");
        ride.serveNextVisitor();
        ride.serveNextVisitor();
        ride.serveNextVisitor();
        ride.serveNextVisitor();
        ride.displayWaitingLine();

        // ============ Part 4: Visit history ============
        ride.recordVisit(visitorOne);
        ride.recordVisit(visitorTwo);
        ride.recordVisit(visitorOne);
        ride.recordVisit(visitorThree);
        ride.recordVisit(visitorFour);

        System.out.println("\n=== Visit lookup (contains calls equals) ===");
        System.out.println("visitorOne has visited: " + ride.hasVisited(visitorOne));
        System.out.println("new visitor 9999 has visited: "
                + ride.hasVisited(new Visitor(9999, "Nobody", 20, "Standard")));
        System.out.println("Total visits recorded: " + ride.getVisitCount());

        System.out.println("\n=== Visit history (arrival order, repeats kept) ===");
        ride.displayHistory();

        System.out.println("\n=== Visit history sorted by age (Visitor.compareTo) ===");
        ride.displayHistoryByAge();

        System.out.println("\n=== Visit history sorted by name then ID (Comparator) ===");
        ride.displayHistoryByNameThenId();

        // ============ Part 5: Running cycles ============
        System.out.println("\n=== Scenario 1: Ride runs a cycle with visitors waiting ===");
        ride.joinQueue(visitorOne);
        ride.joinQueue(visitorTwo);
        ride.joinQueue(visitorThree);
        System.out.println("Cycles before: " + ride.getCyclesRun());
        ride.runCycle();
        ride.displayWaitingLine();
        ride.displayHistory();
        System.out.println("Cycles after: " + ride.getCyclesRun());

        System.out.println("\n=== Scenario 2: Ride refuses with an empty queue ===");
        System.out.println("Cycles before: " + ride.getCyclesRun());
        ride.runCycle();
        System.out.println("Cycles after: " + ride.getCyclesRun());

        System.out.println("\n=== Scenario 3: Ride refuses while closed for inspection ===");
        ride.closeForInspection();
        ride.joinQueue(visitorFour);
        ride.runCycle();
        System.out.println("Cycles after closed refusal: " + ride.getCyclesRun());
        ride.reopenAfterInspection();
        ride.runCycle();
        System.out.println("Cycles after reopened run: " + ride.getCyclesRun());

        System.out.println("\n=== Scenario 4: Show performs even with an empty queue ===");
        System.out.println("Show cycles before: " + show.getCyclesRun());
        show.runCycle();
        System.out.println("Show cycles after: " + show.getCyclesRun());

        // ============ Part 6: Park management ============
        Park park = new Park();
        park.registerAttraction(ride);
        park.registerAttraction(show);

        System.out.println("\n=== Looking up attractions ===");
        System.out.println("Attraction 3001: " + park.getAttractionById(3001));
        System.out.println("Attraction 9999: " + park.getAttractionById(9999));

        System.out.println("\n=== Seats vs distinct visitors ===");
        int seats = park.getSeatsServed(3001);
        int distinct = park.getDistinctVisitorCount();
        System.out.println("Seats served at ride 3001 (repeats counted): " + seats);
        System.out.println("Distinct visitors across the park: " + distinct);
        System.out.println("Difference (repeat visits removed by HashSet): " + (seats - distinct));

        // ============ Part 7: Backing up and restoring ============
        System.out.println("\n========== Part 7: Backup and restore ==========");
        File parkFile = new File("park-backup.txt");
        try {
            ParkIO.save(park, parkFile);

            Park restored = ParkIO.load(parkFile);
            System.out.println("\n=== Restored park matches original ===");
            System.out.println("Attraction count: " + park.getAllAttractions().size()
                    + " -> " + restored.getAllAttractions().size());
            for (Attraction original : park.getAllAttractions()) {
                Attraction copy = restored.getAttractionById(original.getId());
                System.out.println("ID " + original.getId()
                        + " | operator: " + (original.getOperator() == null ? "none"
                                : original.getOperator().getName())
                        + " -> " + (copy.getOperator() == null ? "none"
                                : copy.getOperator().getName())
                        + " | waiting: " + original.getWaitingLine().size()
                        + " -> " + copy.getWaitingLine().size()
                        + " | history: " + original.getVisitCount()
                        + " -> " + copy.getVisitCount()
                        + " | cycles: " + original.getCyclesRun()
                        + " -> " + copy.getCyclesRun());
                if (original instanceof Ride) {
                    System.out.println("  inspection: " + ((Ride) original).getInspectionStatus()
                            + " -> " + ((Ride) copy).getInspectionStatus());
                }
            }
        } catch (IOException e) {
            System.out.println("Backup failed: " + e.getMessage());
        } catch (ParkLoadException e) {
            System.out.println("Restore failed; problems:");
            for (String problem : e.getProblems()) {
                System.out.println("  - " + problem);
            }
        }

        System.out.println("\n=== Missing file (program survives) ===");
        try {
            ParkIO.load(new File("missing-park.txt"));
        } catch (ParkLoadException e) {
            System.out.println("Missing file handled gracefully:");
            for (String problem : e.getProblems()) {
                System.out.println("  - " + problem);
            }
            System.out.println("Continuing with an empty park: "
                    + new Park().getAllAttractions().size() + " attractions");
        }

        System.out.println("\n=== Corrupted file (all problems reported) ===");
        File badFile = new File("bad-park.txt");
        try (PrintWriter w = new PrintWriter(badFile)) {
            w.println("STAFF,1001,Alex Chen,34");
            w.println("UNKNOWN,1,2,3");
            w.println("VISITOR,2001,Taylor Brown,abc,Gold");
            w.println("WAIT,9999,2001");
        } catch (IOException e) {
            System.out.println("Could not create bad test file: " + e.getMessage());
        }
        try {
            ParkIO.load(badFile);
        } catch (ParkLoadException e) {
            System.out.println("Corrupted file reported " + e.getProblems().size() + " problem(s):");
            for (String problem : e.getProblems()) {
                System.out.println("  - " + problem);
            }
        }

        // ============ Part 8: Running the park concurrently ============
        System.out.println("\n========== Part 8: Running the park concurrently ==========");
        Park concurrentPark = new Park();
        Ride concurrentRide = new Ride(7001, "Concurrent Ride", 2);
        Show concurrentShow = new Show(7002, "Concurrent Show", 2);
        concurrentPark.registerAttraction(concurrentRide);
        concurrentPark.registerAttraction(concurrentShow);
        concurrentRide.assignOperator(staffOne);
        concurrentShow.assignOperator(staffTwo);

        for (int i = 1; i <= 6; i++) {
            concurrentRide.joinQueue(
                    new Visitor(9000 + i, "Ride Visitor " + i, 20, "Standard"));
            concurrentShow.joinQueue(
                    new Visitor(9100 + i, "Show Visitor " + i, 20, "Standard"));
        }

        ParkWideTally tally = new ParkWideTally();
        concurrentRide.setTally(tally);
        concurrentShow.setTally(tally);
        concurrentRide.setCyclesToRun(3);
        concurrentShow.setCyclesToRun(3);

        concurrentPark.startRace();
        System.out.println("\nExpected: 2 visitors x 3 cycles x 2 attractions = 12");
        System.out.println("Park-wide total served: " + tally.getTotal());
        System.out.println("Concurrent ride cycles: " + concurrentRide.getCyclesRun());
        System.out.println("Concurrent show cycles: " + concurrentShow.getCyclesRun());
    }
}
