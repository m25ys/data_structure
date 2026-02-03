import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ImgQuadTreeFileCreator {

    public static void main(String[] args) {
        String inputFile = "C:\\Users\\Mohammed\\IdeaProjects\\projectForICS202\\src\\smileyface.txt";
        String toWriteFile = "theNewTextFile.txt";
        try {
            Scanner scanner = new Scanner(new File(inputFile));
            FileWriter writer = new FileWriter(new File(toWriteFile));
            int[][] arrayToStoreTheElements = new int[256][256];
            for (int i = 0; i < 256; i++) {// save the file in 256*256 array
                for (int j = 0; j < 256; j++) {
                    arrayToStoreTheElements[i][j] = scanner.nextInt();
                }
            }
            scanner.close();
            // send the array and x-coordinate and y to the rec
            writer.write(createQuadTree(arrayToStoreTheElements, 0, 0, 256));
            writer.close();
            // to copy the source of the new file
            System.out.println("The representation for the file  saved to " + toWriteFile);

        } catch (IOException e) {
            System.out.println("Unable to read or write file");
            System.exit(1);// to not move to the next code
        }
        Scanner scan = new Scanner(System.in);//  I have taken this from task 2
        System.out.println("Please input the name of the quadtree file to load:");
        String filename = scan.nextLine();
        new ImgQuadTreeDisplayer(filename);

    }

    private static String createQuadTree(int[][] array, int x, int y, int size) {
        if (size == 1) {// here if there is only one value
            return array[x][y] + "\n";
        }

         boolean isTheValueTheSame = true;
         int firstValue = array[x][y];
// check if all the values in specific quadrature is the same or not
// to represent it in one node
        for (int i = x; i < x + size; i++) {
            for (int j = y; j < y + size; j++) {
                if (array[i][j] != firstValue) {
                    isTheValueTheSame = false;
                    break;
                }
            }
        }

        if (isTheValueTheSame) {
            return firstValue + "\n";
        } else {
             int updatedSize = size / 2;
            return "-1\n" +
                    // in the first quadrature
                    createQuadTree(array, x, y, updatedSize) +
                    // in the second quadrature
                    createQuadTree(array, x, y + updatedSize, updatedSize) +
                    // in the third quadrature
                    createQuadTree(array, x + updatedSize, y, updatedSize) +
                    // in the finial quadrature
                    createQuadTree(array, x + updatedSize, y + updatedSize, updatedSize);
        }
    }
}
