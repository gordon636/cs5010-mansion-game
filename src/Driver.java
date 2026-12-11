
import control.WorldConsoleController;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import javax.imageio.ImageIO;
import world.World;
import world.WorldInterface;

/**
 * Driver class that allows us to run our model without the need for a view or
 * controller.
 *
 */
public class Driver {

  /**
   * Main method that runs the world creation.
   *
   * @param args args[0] should be the name of the world text file
   */
  public static void main(String[] args) {

    // If no filename, exit
    if (args.length < 2) {
      System.out
          .println("Please include a filename for world creation and the max number of turns!");
      return;
    }

    String file = args[0];

    int maxTurns;
    try {
      maxTurns = Integer.parseInt(args[1]);
    } catch (NumberFormatException ex) {
      System.out.println("Number of turns must be an integer!");
      return;
    }

    FileReader fileReader;

    try {
      fileReader = new FileReader(file);
    } catch (FileNotFoundException e) {
      // If we can't find the file just exit
      System.out.println("File not found!");
      return;
    }

    // Create the world
    WorldInterface world = new World(fileReader, maxTurns);

    // Draw the world
    BufferedImage worldImage = world.drawWorld();
    String inputFileBaseName = file.substring(0, file.lastIndexOf('.'));

    File outputfile = new File(String.format("%sWorldImage.jpg", inputFileBaseName));
    try {
      ImageIO.write(worldImage, "jpg", outputfile);
    } catch (IOException e) {
      System.out.println("There was an error creating the world output file!");
    }

    Readable input = new InputStreamReader(System.in);
    Appendable output = new PrintStream(System.out);
    new WorldConsoleController(input, output).playGame(world);

  }

}
