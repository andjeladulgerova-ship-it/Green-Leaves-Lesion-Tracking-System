import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

//This class tests the lesion detection and tracking.
public class TestsOnLeafs {
    static Color green = new Color(98, 149, 16);
    static Color brown = new Color(110, 80, 25);
    static int passedTests = 0;
    static int failedTests = 0;

    static BufferedImage greenImage() {
        BufferedImage image = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setColor(green);
        g2d.fillRect(0, 0, 100, 100);
        g2d.dispose();
        return image;
    }

    static void square(BufferedImage image, int x, int y, int size, Color color) {
        Graphics2D g2d = image.createGraphics();
        g2d.setColor(color);
        g2d.fillRect(x, y, size, size);
        g2d.dispose();
    }

    static ArrayList<Lesion> analyze(BufferedImage image) {
        ProcessingImage processor = new ProcessingImage();
        boolean[][] diseasedArea = processor.potentialLesionsDetection(image);
        diseasedArea = processor.fillingSpots(diseasedArea);
        Finder finder = new Finder();
        finder.spotsCounter(diseasedArea, image);
        return finder.getLesionsList();
    }

    static void check(String testName, boolean correct) {
        if (correct) {
            passedTests++;
            System.out.println("TEST PASSED: " + testName);
        } else {
            failedTests++;
            System.out.println("TEST FAILED: " + testName);
        }
    }

    public static void main(String[] args) {
        BufferedImage image1 = greenImage();
        square(image1, 40, 40, 10, brown);
        ArrayList<Lesion> lesions1 = analyze(image1);
        check("one square gives one lesion", lesions1.size() == 1);
        check("area of 10x10 square is 100", lesions1.get(0).getArea() == 100);
        check("perimeter of 10x10 square is 40", lesions1.get(0).getPerimeter() == 40);
        check("centre of 10x10 square is (44.5, 44.5)", lesions1.get(0).getCenterX() == 44.5 && lesions1.get(0).getCenterY() == 44.5);

        ArrayList<Lesion> lesions2 = analyze(greenImage());
        check("healthy leaf has 0 lesions", lesions2.size() == 0);

        BufferedImage image3 = greenImage();
        square(image3, 20, 20, 10, brown);
        square(image3, 60, 60, 10, brown);
        check("two squares gives two lesions", analyze(image3).size() == 2);

        BufferedImage image4 = greenImage();
        square(image4, 40, 40, 20, brown);
        square(image4, 45, 45, 10, new Color(200, 200, 200));
        ArrayList<Lesion> lesions4 = analyze(image4);
        check("hole in the ring is filled (area 400)", lesions4.size() == 1 && lesions4.get(0).getArea() == 400);

        BufferedImage image5 = greenImage();
        square(image5, 0, 40, 10, brown);
        check("lesion tocuhing the edge is removed", analyze(image5).size() == 0);

        BufferedImage image6 = greenImage();
        square(image6, 50, 50, 3, brown);
        check("tiny 3x3 spot is ignored as noise", analyze(image6).size() == 0);

        ArrayList<Lesion> before = analyze(image1);
        ArrayList<Lesion> after = analyze(image1);
        ArrayList<MatchTheLesions> matches = new TrackingLesions(10).track(before, after);
        check("same picture twice: lesion is unchanged", matches.size() == 1 && matches.get(0).getChanges().equals("LESION UNCHANGED"));

        boolean errorShown = false;
        try {
            new leavesLoader("this_file_does_not_exist.png");
        } catch (IllegalArgumentException e) {
            errorShown = true;
        }
        check("missing file gives a clear error", errorShown);

        System.out.println();
        System.out.println(passedTests + " passed, " + failedTests + " failed");

    }
}