# Green-Leaves-Lesion-Tracking-System
My senior project with topic Green Leaves Lesion Tracking System
Green Leaves Lesion Tracking System
A Java application that detects disease lesions on photos of green leaves, measures each lesion, and tracks how the lesions change between two photos of the same leaf taken at different times.
AUBG Senior Project (COS 4091), 2026. Author: Andzhela Dyulgerova.
Features
Detects possible lesion pixels with colour rules (brown and very dark pixels)
Fills the light holes inside lesions
Groups lesion pixels into separate lesions using Breadth-First Search
Measures each lesion: area, perimeter, centre, mean brightness and brightness variance (Welford's algorithm)
Removes background regions (touching the image border) and noise (fewer than 20 pixels)
Saves a copy of the image with the detected lesions coloured red
Saves the measurements of all lesions to a text file
Tracks lesions between two photos: grew, shrank, unchanged, new or disappeared, and reports the change of the total diseased area
Project structure
Green leaves system/
├── leavesLoader.java        loads the image file
├── ProcessingImage.java     colour rules and hole filling
├── Finder.java              Breadth-First Search, finds and measures the lesions
├── Lesion.java              stores the measurements of one lesion
├── TrackingLesions.java     matches lesions between two photos
├── MatchTheLesions.java     the result of tracking one lesion
├── ResultsSaver.java        saves the results to a text file
├── Leaves2Main.java         analyses one photo
├── TrackingMain.java        compares two photos
├── TestsOnLeafs.java        automatic tests
├── Benchmark.java           measures the running time
├── CreatingTestImage.java   creates the edited test photo
└── images/
    ├── leaf.jpeg            original test photo
    └── leaf_later.png       edited photo for testing the tracking
Requirements
Java Development Kit (JDK) 22 or newer (developed and tested with JDK 25 on macOS)
No external libraries. Only the standard Java library is used.
How to run
Open a terminal in the project folder and run one of these commands:
Command	What it does
java Leaves2Main.java	Analyses images/leaf.jpeg, prints all lesions, saves images/processed_leaf.png and images/lesions.txt
java TrackingMain.java	Compares images/leaf.jpeg and images/leaf_later.png and prints the changes
java TestsOnLeafs.java	Runs the automatic tests
java Benchmark.java	Measures the running time for images of different sizes
java CreatingTestImage.java	Creates images/leaf_later.png again
The program must be started from the project folder, because the images are read from the images folder using relative paths.
Example output
Analysing one photo (Leaves2Main):
Lesion{id=10, area=1233, perimeter=178, centerX=316.7, centerY=119.8, meanBrightness=99.4, varianceBrightness=1306.5}
Total spots detected: 19
Total diseased pixels detected: 9819
The processed image was saved to: images/processed_leaf.png
Lesion details saved to: images/lesions.txt
Tracking (TrackingMain):
LESION UNCHANGED: spot 1 -> spot 1 (area 1656 -> 1656)
LESION GREW: spot 12 -> spot 13 (area 998 -> 1248)
LESION DISAPPEARED: spot 14 (area 123 )
NEW LESION DETECTED: spot 3 (area 194 )
Total diseased area: 9819 -> 10140 pixels (+3.3%)
Tests (TestsOnLeafs):
TEST PASSED: area of 10x10 square is 100
TEST PASSED: perimeter of 10x10 square is 40
...
11 passed, 0 failed
Invalid input:
Error loading or processing the image: Image couldn't be loaded from: images/nothing.png
Performance
Image size	Pixels	Average time
258 × 193	49,794	14.1 ms
516 × 387 (test photo)	199,692	30.5 ms
1032 × 774	798,768	91.0 ms
1548 × 1161	1,797,228	165.8 ms
2064 × 1548	3,195,072	305.9 ms
The running time grows linearly with the number of pixels, O(width × height).
Limitations
Brown background (for example soil) can be detected as a lesion. Regions touching the image border are removed, but real lesions connected to such regions are removed too. Best results are achieved with a plain, non-brown background.
For tracking, both photos must be taken from the same position, distance and lighting.
All measurements are in pixels, not in real units.
Sources
Barbedo, J. G. A. (2013). Digital image processing techniques for detecting, quantifying and classifying plant diseases. SpringerPlus, 2, 660.
Cormen, T. H. et al. (2022). Introduction to Algorithms (4th ed.). MIT Press.
Gonzalez, R. C., & Woods, R. E. (2018). Digital Image Processing (4th ed.). Pearson.
Welford, B. P. (1962). Note on a method for calculating corrected sums of squares and products. Technometrics, 4(3), 419–420.
