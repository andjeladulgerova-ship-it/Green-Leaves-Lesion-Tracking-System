import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class TrackingMain {

    static ArrayList<Lesion> analyze(String path) {
        leavesLoader loader = new leavesLoader (path);
        BufferedImage image = loader.getImage();
        ProcessingImage processor = new ProcessingImage();
        boolean[][] diseasedArea = processor.potentialLesionsDetection(image);
        diseasedArea = processor.fillingSpots(diseasedArea);
        Finder finder = new Finder();
        finder.spotsCounter(diseasedArea, image);

        for (Lesion lesion : finder.getLesionsList()) {
            System.out.println(lesion);
        }
        return finder.getLesionsList();
    }

    public static void main(String[] args) {
        String earlierPhoto = "/Users/andjeladulgerova/Desktop/leaf.jpeg";
        String laterPhoto = "/Users/andjeladulgerova/Desktop/leaf_later.png";
        System.out.println("Analyzing earlier photo: " + earlierPhoto);
        ArrayList<Lesion> earlierLesions = analyze(earlierPhoto);
        System.out.println("Analyzing later photo: " + laterPhoto);
        ArrayList<Lesion> laterLesions = analyze(laterPhoto);

        TrackingLesions tracker = new TrackingLesions(50);
        ArrayList<MatchTheLesions> matches = tracker.track(earlierLesions, laterLesions);

        System.out.println("=== Changes in lesions between the two photos ===");
        for (MatchTheLesions match : matches) {
            System.out.println(match);
        }
    }
}