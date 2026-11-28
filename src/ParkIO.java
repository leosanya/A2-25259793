import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/**
 * Saves and restores a park using one tagged record per line.
 *
 * <p>Field values are assumed not to contain commas or semicolons.</p>
 */
public class ParkIO {
    /**
     * Writes the park to storage, in dependency order: staff and visitors
     * first, then attractions, then the lines referencing them.
     *
     * @param park the park to save
     * @param file the destination file
     * @throws IOException when the file cannot be written
     */
    public static void save(Park park, File file) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(file))) {
            HashSet<Staff> staffSeen = new HashSet<Staff>();
            HashSet<Visitor> visitorsSeen = new HashSet<Visitor>();
            for (Attraction a : park.getAllAttractions()) {
                if (a.getOperator() != null) {
                    staffSeen.add(a.getOperator());
                }
                visitorsSeen.addAll(a.getWaitingLine());
                visitorsSeen.addAll(a.getVisitHistory());
            }

            for (Staff s : staffSeen) {
                w.write("STAFF," + s.getId() + "," + s.getName() + "," + s.getAge()
                        + "," + s.getRole());
                w.newLine();
            }
            System.out.println("ParkIO: wrote " + staffSeen.size() + " staff records");

            for (Visitor v : visitorsSeen) {
                w.write("VISITOR," + v.getId() + "," + v.getName() + "," + v.getAge()
                        + "," + v.getMembership());
                w.newLine();
            }
            System.out.println("ParkIO: wrote " + visitorsSeen.size() + " visitor records");

            for (Attraction a : park.getAllAttractions()) {
                int operatorId = a.getOperator() == null ? 0 : a.getOperator().getId();
                if (a instanceof Ride) {
                    Ride ride = (Ride) a;
                    w.write("ATTR,RIDE," + a.getId() + "," + a.getName() + ","
                            + a.getMaxVisitorsPerCycle() + "," + a.getCyclesRun() + ","
                            + operatorId + "," + ride.isClosed() + "," + ride.getLastInspection());
                } else {
                    w.write("ATTR,SHOW," + a.getId() + "," + a.getName() + ","
                            + a.getMaxVisitorsPerCycle() + "," + a.getCyclesRun() + ","
                            + operatorId + ",,");
                }
                w.newLine();
            }
            System.out.println("ParkIO: wrote " + park.getAllAttractions().size()
                    + " attraction records");

            for (Attraction a : park.getAllAttractions()) {
                for (Visitor v : a.getWaitingLine()) {
                    w.write("WAIT," + a.getId() + "," + v.getId());
                    w.newLine();
                }
            }
            for (Attraction a : park.getAllAttractions()) {
                for (Visitor v : a.getVisitHistory()) {
                    w.write("HIST," + a.getId() + "," + v.getId());
                    w.newLine();
                }
            }
            System.out.println("ParkIO: wrote waiting lines and visit histories");
        } catch (IOException e) {
            System.out.println("ParkIO: save failed - " + e.getMessage());
            throw e;
        }
    }

    /**
     * Loads a park from storage, reporting every bad line before failing.
     *
     * @param file the source file
     * @return a complete restored park
     * @throws ParkLoadException when the file is unreadable or any line is bad
     */
    public static Park load(File file) throws ParkLoadException {
        List<String> problems = new ArrayList<String>();
        Map<Integer, Staff> staffById = new HashMap<Integer, Staff>();
        Map<Integer, Visitor> visitorById = new HashMap<Integer, Visitor>();
        Map<Integer, Attraction> attractions = new HashMap<Integer, Attraction>();

        try (BufferedReader r = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;
            while ((line = r.readLine()) != null) {
                lineNumber++;
                try {
                    String[] f = line.split(",", -1);
                    switch (f[0]) {
                        case "STAFF":
                            requireFields(f, 5);
                            int staffId = parseInt(f[1]);
                            staffById.put(staffId, new Staff(staffId, f[2], parseInt(f[3]), f[4]));
                            break;
                        case "VISITOR":
                            requireFields(f, 5);
                            int visitorId = parseInt(f[1]);
                            visitorById.put(visitorId,
                                    new Visitor(visitorId, f[2], parseInt(f[3]), f[4]));
                            break;
                        case "ATTR":
                            requireFields(f, 9);
                            int attrId = parseInt(f[2]);
                            int max = parseInt(f[4]);
                            int cycles = parseInt(f[5]);
                            int operatorId = parseInt(f[6]);
                            Attraction a;
                            if ("RIDE".equals(f[1])) {
                                Ride ride = new Ride(attrId, f[3], max);
                                ride.restoreInspection(Boolean.parseBoolean(f[7]), f[8]);
                                a = ride;
                            } else if ("SHOW".equals(f[1])) {
                                a = new Show(attrId, f[3], max);
                            } else {
                                throw new IllegalArgumentException("unknown attraction type: " + f[1]);
                            }
                            if (operatorId != 0) {
                                Staff operator = staffById.get(operatorId);
                                if (operator == null) {
                                    throw new IllegalArgumentException(
                                            "unknown operator ID: " + operatorId);
                                }
                                a.assignOperator(operator);
                            }
                            a.restoreCounters(cycles);
                            attractions.put(attrId, a);
                            break;
                        case "WAIT":
                        case "HIST":
                            requireFields(f, 3);
                            Attraction target = attractions.get(parseInt(f[1]));
                            Visitor visitor = visitorById.get(parseInt(f[2]));
                            if (target == null) {
                                throw new IllegalArgumentException("unknown attraction ID: " + f[1]);
                            }
                            if (visitor == null) {
                                throw new IllegalArgumentException("unknown visitor ID: " + f[2]);
                            }
                            if ("WAIT".equals(f[0])) {
                                target.joinQueue(visitor);
                            } else {
                                target.recordVisit(visitor);
                            }
                            break;
                        default:
                            throw new IllegalArgumentException("unknown tag: " + f[0]);
                    }
                } catch (RuntimeException e) {
                    problems.add("line " + lineNumber + ": " + e.getMessage());
                }
            }
        } catch (IOException e) {
            problems.add("cannot read file: " + e.getMessage());
        }

        if (!problems.isEmpty()) {
            throw new ParkLoadException(problems);
        }
        return Park.restore(attractions.values());
    }

    private static void requireFields(String[] fields, int expected) {
        if (fields.length < expected) {
            throw new IllegalArgumentException(
                    "expected at least " + expected + " fields, got " + fields.length);
        }
    }

    private static int parseInt(String text) {
        return Integer.parseInt(text);
    }
}
