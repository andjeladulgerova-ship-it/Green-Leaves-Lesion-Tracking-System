import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Locale;

//saves the mesurements int a file.
public class Results {
    public void saveToFile(ArrayList<Lesion> lesions, String path) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(path))) {
            writer.println("Area,Perimeter,CenterX,CenterY,MeanBrightness,VarianceBrightness");
            for (Lesion lesion : lesions) {
                writer.println(String.format(Locale.US, "%d,%d,%d,%.1f,%.1f,%.1f,%.1f",
                        lesion.getId(), lesion.getArea(), lesion.getPerimeter(),
                        lesion.getCenterX(), lesion.getCenterY(), lesion.getMeanBrightness(), lesion.getVarianceBrightness()));
            }
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }   
    }
}