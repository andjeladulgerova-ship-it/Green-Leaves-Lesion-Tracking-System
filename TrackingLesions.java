import java.util.ArrayList;

//This class matches lesions between the two images, using greedy nearest-centre algorithm.
public class TrackingLesions {
    private double distanceMax;

    public TrackingLesions(double distanceMax) {
        this.distanceMax = distanceMax;
    }

    //This method matches the closest pairs of lesions first.
    //The unmatched lesions are showed as new or dissapeared.
    public ArrayList<MatchTheLesions> track(ArrayList<Lesion> before, ArrayList<Lesion> after) {
        ArrayList<double[]> pairs = new ArrayList<>();
        for (int i = 0; i < before.size(); i++) {
            for (int j = 0; j < after.size(); j++) {
                double distancex = before.get(i).getCenterX() - after.get(j).getCenterX();
                double distancey = before.get(i).getCenterY() - after.get(j).getCenterY();
                double distance = Math.hypot(distancex, distancey);
                if (distance <= distanceMax) {
                    pairs.add(new double[]{distance, i, j});
                }
            }
        }

        pairs.sort((a, b) -> Double.compare(a[0], b[0]));

        boolean [] beforeMatched = new boolean[before.size()];
        boolean [] afterMatched = new boolean[after.size()];
        ArrayList<MatchTheLesions> matches = new ArrayList<>();
        for (double[] pair : pairs) {
            int i = (int) pair[1];
            int j = (int) pair[2];
            if (!beforeMatched[i] && !afterMatched[j]) {
                beforeMatched[i] = true;
                afterMatched[j] = true;
                matches.add(new MatchTheLesions(before.get(i), after.get(j)));
            }
        }

        for (int i = 0; i < before.size(); i++) {
            if (!beforeMatched[i]) {
                matches.add(new MatchTheLesions(before.get(i), null));
            }
        }
        for (int j = 0; j < after.size(); j++) {
            if (!afterMatched[j]) {
                matches.add(new MatchTheLesions(null, after.get(j)));
            }
        }
        return matches;
    }
}