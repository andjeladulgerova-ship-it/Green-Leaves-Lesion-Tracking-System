import java.awt.image.BufferedImage;
import java.util.ArrayDeque;

public class ProcessingImage {
    private static final int RED_MIN = 60;
    private static final int RED_MAX = 180;
    private static final int GREEN_MIN = 20;
    private static final int GREEN_MAX = 120;
    private static final int BLUE_MAX = 100;
    private static final double RED_DOMINANCE = 1.15; 

    private static final int DARK_LIMIT = 70;
    private static final int DARK_GREEN_TOLERANCE = 10;

    //This method cheacks every pixel using the brown and dark rule.
    //The method returns a map, in which the possible lesion pixels are marked as true.
    public boolean[][] potentialLesionsDetection(BufferedImage image) {
        boolean [][] pixelsOfDiseasedArea = new boolean[image.getWidth()][image.getHeight()];
        for (int x = 0; x < image.getWidth(); x++) {
            for (int y = 0; y < image.getHeight(); y++) {
                int pixel = image.getRGB(x, y);
                int red = (pixel >> 16) & 0xff;
                int green = (pixel >> 8) & 0xff;
                int blue = pixel & 0xff;

                //A common method for detecting the pixels though color criteria is use colour thresholds.
                //plant diseases in leaf images (Barbedo, 2013)
                boolean darkBrownSpots = red < DARK_LIMIT && green < DARK_LIMIT  && blue < DARK_LIMIT && green <= red + DARK_GREEN_TOLERANCE;

                if (red >= RED_MIN && red <= RED_MAX && 
                green >= GREEN_MIN && green <= GREEN_MAX &&
                blue <= BLUE_MAX && 
                red > green * RED_DOMINANCE && 
                red > blue * RED_DOMINANCE ||
                darkBrownSpots) {
                    pixelsOfDiseasedArea[x][y] = true;
                } else {
                    pixelsOfDiseasedArea[x][y] = false;
                }
            }        
        }
        return pixelsOfDiseasedArea;  
    }
    //This method fills the holes insiide the lesions with the help of BFS algorithm.
    //(based on the hole-filling method in Gonzalez & Woods, Digital Image Processing, 2018)
    public boolean [][] fillingSpots(boolean [][] diseased) {
        int width = diseased.length;
        int height = diseased[0].length;
        boolean [][] outsideOfTheSPots= new boolean[width][height];
        ArrayDeque<int[]> queue = new ArrayDeque<>();

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                boolean itsOnTheEdge = x == 0 || y ==0 || x == width - 1 || y == height - 1;
                if (itsOnTheEdge && !diseased[x][y]) {
                    queue.add(new int[]{x, y});
                    outsideOfTheSPots[x][y] = true;
                }
            }
        }
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int currX = current[0];
            int currY = current[1];

            int[][] neighbors = {
                {currX - 1, currY}, {currX + 1, currY},
                {currX, currY - 1}, {currX, currY + 1}
            };
            for (int[] n : neighbors) {
                int nx = n[0];
                int ny = n[1];
                if (nx >= 0 && nx < width && ny >= 0 && ny < height && !diseased[nx][ny] && !outsideOfTheSPots[nx][ny]) {
                    outsideOfTheSPots[nx][ny] = true;
                    queue.add(new int[]{nx, ny});
                }
            }
        }
        int filledSpotsCount = 0;
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                if (!outsideOfTheSPots[x][y] && !diseased[x][y]) {
                    diseased[x][y] = true;
                    filledSpotsCount++;
                }
            }
        }
        return diseased;
    }
}
