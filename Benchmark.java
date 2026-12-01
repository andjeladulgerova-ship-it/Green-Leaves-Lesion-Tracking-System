import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

//This class measures the running time of diferent sizes images and prints the time complexity.
public class Benchmark {

    static BufferedImage resize(BufferedImage original, double factor) {
        int width = (int) (original.getWidth() * factor);
        int height = (int) (original.getHeight() * factor);
        BufferedImage resized = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = resized.createGraphics();
        g.drawImage(original, 0, 0, width, height, null);
        g.dispose();
        return resized;
    }

    static void analyze(BufferedImage image) {
        ProcessingImage processor = new ProcessingImage();
        boolean[][] diseasedArea = processor.potentialLesionsDetection(image);
        diseasedArea = processor.fillingSpots(diseasedArea);
        Finder finder = new Finder();
        finder.spotsCounter(diseasedArea, image);
    }

    public static void main(String[] args) {
        leavesLoader loader = new leavesLoader("images/leaf.jpeg");
        BufferedImage original = loader.getImage();

        double[] factors = {0.5, 1, 2, 3, 4};

        for (double factor : factors) {
            BufferedImage image = resize(original, factor);
            long pixels = (long) image.getWidth() * image.getHeight();

            analyze(image);


            long total = 0;
            int run = 5;
            for (int r = 0; r < run; r++) {
                long start = System.nanoTime();
                analyze(image);
                total += System.nanoTime() - start;
            }
            double averageTimeMs = total / (double) run / 1_000_000;
            double perMillionPixels = averageTimeMs / (pixels / 1_000_000.0);

            System.out.println(image.getWidth() + "x" + image.getHeight() + ":" + pixels + " pixels, " + averageTimeMs + " ms, " + perMillionPixels + " ms per million pixels");

        }
    }
}