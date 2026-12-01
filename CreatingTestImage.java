import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

//This class creates a test image to test the tracking.
//larger lesion, one dissapeared and one new.
public class CreatingTestImage {
    public static void main(String[] args) throws Exception {
        leavesLoader loader = new leavesLoader("images/leaf.jpeg");
        BufferedImage image = loader.getImage();
        Graphics2D g2d = image.createGraphics();

        Color brown = new Color(110, 80, 25);
        Color green = new Color(98, 149, 16);

        g2d.setColor(brown);
        g2d.fillOval(349 - 20, 259 - 20, 40, 40);

        g2d.setColor(green);
        g2d.fillOval(381 - 12, 190 - 12, 24, 24);

        g2d.setColor(brown);
        g2d.fillOval(160 - 8, 280 - 8, 16, 16);

        g2d.dispose();
        ImageIO.write(image, "png", new File("images/leaf_later.png"));
        System.out.println("saved leaf_later.png");
    }
}
