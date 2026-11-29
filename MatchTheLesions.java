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
            return "NEW lesion detected: " + after.toString();
        }
        if (after == null) {
            return "Lesion disappeared: " + before.toString();
        }
        double change = (double) (after.getArea() - before.getArea()) / before.getArea();
        if (change > 0.1) {
            return "Lesion grew: " + before.toString() + " -> " + after.toString();
        } else if (change < -0.1) {
            return "Lesion shrank: " + before.toString() + " -> " + after.toString();
        } else {
            return "Lesion unchanged: " + before.toString() + " -> " + after.toString();
        }
    }

    @Override
    public String toString() {
        String changes = getChanges();
        if (changes.equals("NEW lesion detected: " + after.toString())) {
            return changes;
        } else if (changes.equals("Lesion disappeared: " + before.toString())) {
            return changes;
        } else {
            return "Lesion comparison: " + before.toString() + " -> " + after.toString() + ". Changes: " + changes;
        }
    }
}