import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

//This class loads the leaf image that is provided from the file path and stores it as a BufferedImage object.
//The class stops running if the file cannot be read, found, or is not supported and notifies the user.
public class leavesLoader {
    private BufferedImage image;

    public leavesLoader(String imagePath) {
        try {
            image = ImageIO.read(new File(imagePath));
        } catch (IOException e) {
            throw new IllegalArgumentException("Image couldn't be loaded from: " + imagePath, e);
        }
        if (image == null) {
            throw new IllegalArgumentException("Image is not a supported format: " + imagePath);
        }
    }

    public BufferedImage getImage() {
        return image;
    }

    public void fixImage(BufferedImage image) {
        this.image = image;
    }
}   