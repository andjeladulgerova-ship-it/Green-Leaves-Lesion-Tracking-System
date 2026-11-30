public class MatchTheLesions {
    private Lesion before;
    private Lesion after;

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

    public String getChanges() {
        if (before == null) {
            return "NEW LESION DETECTED";
        }
        if (after == null) {
            return "LESION DISAPPEARED";
        }
        double change = (double) (after.getArea() - before.getArea()) / before.getArea();
        if (change > 0.1) {
            return "LESION GROWED";
        } else if (change < -0.1) {
            return "LESION SHRANK";
        } else {
            return "LESION UNCHANGED";
        }
    }

    @Override
    public String toString() {
        String changes = getChanges();
        if (changes.equals("NEW LESION DETECTED")) {
            return changes + ": spot" + after.getId() + " (area " + after.getArea() + " )"; 
        } else if (changes.equals("LESION DISAPPEARED")) {
            return changes + ": spot " + before.getId() + " (area " + before.getArea() + " )";
        } else {
            return changes + ": spot " + before.getId() + " -> spot " + after.getId() + " (area " + before.getArea() + " -> " + after.getArea() + ")";
        }
    }
}