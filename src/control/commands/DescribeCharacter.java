package control.commands;

import control.WorldCommand;
import java.io.IOException;
import java.util.Scanner;
import world.WorldInterface;

/**
 * Represents the command used to describe a protagonist character in the world.
 *
 */
public class DescribeCharacter implements WorldCommand {
  private Scanner scan;
  private Appendable out;
  private String name;
  private String description;

  /**
   * Generate an add character command from character type, name, max items, and
   * space name.
   *
   * @param scan A scanner object to read input from the user
   * @param out  An appendable to show output
   * @throws IllegalArgumentException If scan is null
   * @throws IllegalArgumentException If out is null
   * @throws IllegalStateException    If there is an error writing the output file
   * 
   */
  public DescribeCharacter(Scanner scan, Appendable out)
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
      this.out.append("Which character would you like to describe?\n");
    } catch (IOException e) {
      throw new IllegalStateException("An error occured writing the result");
    }

    // Consume line break from previous input
    this.scan.nextLine();
    this.name = this.scan.nextLine();
  }

  @Override
  public void go(WorldInterface m) throws IllegalArgumentException {
    if (m == null) {
      throw new IllegalArgumentException("Model cannot be null!");
    }

    this.description = m.describeCharacter(this.name);

  }

  @Override
  public String success() {
    return this.description;
  }

}
