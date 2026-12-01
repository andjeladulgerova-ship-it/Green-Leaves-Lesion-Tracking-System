import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

//This class makes an analysis of the leaf image, prints all lesions and makes a copy of the image with the diseased pixels marked in red.
public class Leaves2Main {
    public static void main(String[] args) {
        try {
            leavesLoader loader = new leavesLoader("images/leaf.jpeg");
            BufferedImage image = loader.getImage();

            System.out.println("Successfully loaded: " + (image != null));
            System.out.println("Image dimensions: " + image.getWidth() + "x" + image.getHeight());
            ProcessingImage processor = new ProcessingImage();
            boolean[][] diseasedArea = processor.potentialLesionsDetection(image);
            diseasedArea = processor.fillingSpots(diseasedArea);

            Finder finder = new Finder();
            int spotsCount = finder.spotsCounter(diseasedArea, image);

            for (Lesion lesion : finder.getLesionsList()) {
                System.out.println(lesion);
            }
            System.out.println("Total spots detected: " + spotsCount);

            boolean[][] realSpots = finder.getRealSpots();
            int diseasedPixelCount = 0;
            for (int x = 0; x < image.getWidth(); x++) {
                for (int y = 0; y < image.getHeight(); y++) {
                    if (realSpots[x][y]) {
                        diseasedPixelCount++;
                        image.setRGB(x, y, 0xFFFF0000);
                    }
                }
            }

            System.out.println("Total diseased pixels detected: " + diseasedPixelCount);

            ImageIO.write(image, "png", new File("images/processed_leaf.png"));
            System.out.println("The processed image was saved to: images/processed_leaf.png");

            Results saver = new Results();
            saver.saveToFile(finder.getLesionsList(), "images/lesions.txt");
            System.out.println("Lesion details saved to: images/lesions.txt");
        } catch (Exception e) {
            System.err.println("Error loading or processing the image: " + e.getMessage());
        }

    }
}