package control.commands;

import control.WorldCommand;
import java.io.IOException;
import java.util.Scanner;
import world.WorldInterface;

/**
 * Represents the command used to move the target pet.
 *
 */
public class MovePet implements WorldCommand {
  private Scanner scan;
  private Appendable out;
  private String newSpace;

  /**
   * Generate a move pet command from the name of the new space they are moving
   * to.
   *
   * @param scan A scanner object to read input from the user
   * @param out  An appendable to show output
   * @throws IllegalArgumentException If scan is null
   * @throws IllegalArgumentException If out is null
   */
  public MovePet(Scanner scan, Appendable out)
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
      this.out.append("Which space should the pet be moved to?\n");
    } catch (IOException e) {
      throw new IllegalStateException("An error occured writing the result");
    }

    // Consume line break from previous input
    this.scan.nextLine();
    this.newSpace = this.scan.nextLine();

  }

  @Override
  public void go(WorldInterface m) throws IllegalArgumentException, IllegalStateException {
    if (m == null) {
      throw new IllegalArgumentException("Model cannot be null!");
    }

    m.movePet(this.newSpace);

  }

  @Override
  public String success() {
    return String.format("Target pet moved to %s!", this.newSpace);

  }

}
