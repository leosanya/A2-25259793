# A2-25259793 — Theme Park Attraction & Visitor Management

## About

This Java console program simulates one day at a theme park. Its scripted demonstration shows how visitors queue for rides and shows, how attractions serve them, and how the park saves and restores its records.

## Build

```bash
javac -encoding UTF-8 -d out src/*.java
```

## Run

```bash
java -cp out AssignmentTwo
```

## Part map

| Part | Where to look |
| --- | --- |
| 1 | `Visitor.java` and `Staff.java` model the people in the park. |
| 2 | `Attraction.java`, `Ride.java`, `Show.java`, `Toilet.java`, and `Inspectable.java` model attractions and inspectable facilities. |
| 3 | `Attraction.waitingLine` uses an `ArrayDeque` to serve visitors in arrival order. |
| 4 | `Attraction.visitHistory` uses an `ArrayList` to keep visits, including repeats. `VisitorNameIdComparator.java` orders visitors by name and then ID. |
| 5 | `Attraction.runCycle()` serves a batch using the `canRunCycle()` rule supplied by `Ride` or `Show`. |
| 6 | `Park.java` uses a `HashMap` for attraction lookup and a `HashSet` to count distinct visitors. |
| 7 | `ParkIO.java` writes and restores the park. `ParkLoadException.java` reports problems found during loading. |
| 8 | `Park.startRace()` runs attractions concurrently, and `ParkWideTally.java` tracks the shared served count. |

## Notes

The project builds with Java 21 and uses only the Java standard library. The demonstration prints its activity to the console.
