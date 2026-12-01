import java.awt.image.BufferedImage;
import java.util.ArrayList;

//This class makes a analysis of two images, and prints how much the leaf has changed and how.
public class TrackingMain {
    
    private static final double MAX_DISTANCE = 50.0;

    //This method makes an anlysis on one image and returns the list of lesions.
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
        try {
            String earlierPhoto = "images/leaf.jpeg";
            String laterPhoto = "images/leaf_later.png";
            System.out.println("Analyzing earlier photo: " + earlierPhoto);
            ArrayList<Lesion> earlierLesions = analyze(earlierPhoto);
            System.out.println("Analyzing later photo: " + laterPhoto);
            ArrayList<Lesion> laterLesions = analyze(laterPhoto);

            TrackingLesions tracker = new TrackingLesions(MAX_DISTANCE);
            ArrayList<MatchTheLesions> matches = tracker.track(earlierLesions, laterLesions);

            System.out.println("=== Changes in lesions between the two photos ===");
            for (MatchTheLesions match : matches) {
                System.out.println(match);
            }    

            int totalBefore = 0;
            for (Lesion lesion : earlierLesions) {
                totalBefore += lesion.getArea();
            }
            int totalAfter = 0;
            for (Lesion lesion : laterLesions) {
                totalAfter += lesion.getArea(); 
            }
            double percentageChange = 100.0 * (totalAfter - totalBefore) / totalBefore;
            System.out.printf("Total diseased area: %d -> %d pixels (%+.1f%%)%n", totalBefore, totalAfter, percentageChange);
        }
        catch (Exception e) {
            System.err.println("Error loading or processing the images: " + e.getMessage());
        }
    }
}