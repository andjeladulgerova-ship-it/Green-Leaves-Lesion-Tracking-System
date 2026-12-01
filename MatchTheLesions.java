public class MatchTheLesions {
    private static final double CHANGE_THRESHOLD = 0.10;
    private final Lesion before;
    private final Lesion after;

    //The results of the tracking.
    //In the class, before is null for a new lesion, while after is null for a disapeared.
    public MatchTheLesions(Lesion before, Lesion after) {
        this.before = before;
        this.after = after;
    }

    public Lesion getBefore() {
        return before;
    }
    public Lesion getAfter() {
        return after;
    }

    //This method returns the changes in the lesion(NEW, DISAPPEARED, GREW, SHRUNK, UNCHANGED)
    public String getChanges() {
        if (before == null) {
            return "NEW LESION DETECTED";
        }
        if (after == null) {
            return "LESION DISAPPEARED";
        }
        double change = (double) (after.getArea() - before.getArea()) / before.getArea();
        if (change > CHANGE_THRESHOLD) {
            return "LESION GREW";
        } else if (change < -CHANGE_THRESHOLD) {
            return "LESION SHRANK";
        } else {
            return "LESION UNCHANGED";
        }
    }

    @Override
    public String toString() {
        String changes = getChanges();
        if (changes.equals("NEW LESION DETECTED")) {
            return changes + ": spot " + after.getId() + " (area " + after.getArea() + " )"; 
        } else if (changes.equals("LESION DISAPPEARED")) {
            return changes + ": spot " + before.getId() + " (area " + before.getArea() + " )";
        } else {
            return changes + ": spot " + before.getId() + " -> spot " + after.getId() + " (area " + before.getArea() + " -> " + after.getArea() + ")";
        }
    }
}