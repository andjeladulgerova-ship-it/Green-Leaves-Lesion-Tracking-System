import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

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

    
}