package control.commands;

import control.WorldCommand;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import world.WorldInterface;

/**
 * Represents the command used to save an image of the world.
 *
 */
public class SaveWorldImage implements WorldCommand {

  /**
   * Generate a move character command from the name of the new space they are
   * moving to.
   *
   */
  public SaveWorldImage() {
  }

  @Override
  public void go(WorldInterface m) throws IllegalArgumentException, IllegalStateException {
    if (m == null) {
      throw new IllegalArgumentException("Model cannot be null!");
    }

    // Draw the world
    BufferedImage worldImage = m.drawWorld();

    File outputfile = new File(String.format("WorldImage.jpg"));
    try {
      ImageIO.write(worldImage, "png", outputfile);
    } catch (IOException e) {
      throw new IllegalStateException("An error occured saving the world image!");
    }

  }

  @Override
  public String success() {
    return "The world image was saved successfully!";
  }

}
