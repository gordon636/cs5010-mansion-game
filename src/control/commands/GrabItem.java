package control.commands;

import control.WorldCommand;
import java.io.IOException;
import java.util.Scanner;
import world.WorldInterface;

/**
 * Represents the command used to when a character grabs an item.
 *
 */
public class GrabItem implements WorldCommand {
  private Scanner scan;
  private Appendable out;
  private String itemName;

  /**
   * Generate a move character command from the name of the new space they are
   * moving to.
   *
   * @param scan A scanner object to read input from the user
   * @param out  An appendable to show output
   * @throws IllegalArgumentException If scan is null
   * @throws IllegalArgumentException If out is null
   * @throws IllegalStateException    If there is an error writing the output file
   * 
   */
  public GrabItem(Scanner scan, Appendable out)
      throws IllegalArgumentException, IllegalStateException {

    if (scan == null) {
      throw new IllegalArgumentException("Scan cannot be null!");
    }

    if (out == null) {
      throw new IllegalArgumentException("out cannot be null!");
    }

    this.out = out;
    this.scan = scan;

    try {
      this.out.append("Which item will you grab?\n");
    } catch (IOException e) {
      throw new IllegalStateException("An error occured writing the result");
    }

    // Consume line break from previous input
    this.scan.nextLine();
    this.itemName = this.scan.nextLine();
  }

  @Override
  public void go(WorldInterface m) throws IllegalArgumentException {
    if (m == null) {
      throw new IllegalArgumentException("Model cannot be null!");
    }

    m.grabItem(this.itemName);
  }

  @Override
  public String success() {
    return String.format("Added %s to inventory!", this.itemName);

  }

}
