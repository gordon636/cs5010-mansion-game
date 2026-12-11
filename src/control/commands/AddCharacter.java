package control.commands;

import character.ProtagonistCharacterTypes;
import control.WorldCommand;
import java.io.IOException;
import java.util.Scanner;
import world.WorldInterface;

/**
 * Represents the command used to add a protagonist character to the world.
 *
 */
public class AddCharacter implements WorldCommand {
  private Scanner scan;
  private Appendable out;
  private ProtagonistCharacterTypes characterType;
  private String name;
  private int maxItems;
  private String spaceName;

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
  public AddCharacter(Scanner scan, Appendable out)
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
      this.out.append("Choose a character type (cpu of player):\n");
      String characterType;
      while (true) {
        characterType = scan.next();
        if ("cpu".equalsIgnoreCase(characterType) || "player".equalsIgnoreCase(characterType)) {
          break;
        }
        this.out.append("Character type must either be 'cpu' or 'player'!\n");
      }

      // Consume line break from above input
      this.scan.nextLine();

      this.out.append("Choose a name for the character:\n");
      String name = this.scan.nextLine();

      this.out.append("How many items can the character hold?\n");
      int maxItems;
      while (true) {
        while (!this.scan.hasNextInt()) {
          this.out.append("Must be a number!");
          scan.next();
        }
        maxItems = this.scan.nextInt();
        if (maxItems > 0) {
          break;
        }
        this.out.append(String.format("%s must be able to hold at least one item\n", name));
      }

      // Consume line break from above input
      this.scan.nextLine();
      this.out.append("What space will the character start in?\n");
      String spaceName = this.scan.nextLine();

      this.spaceName = spaceName;
      this.characterType = "cpu".equalsIgnoreCase(characterType)
          ? ProtagonistCharacterTypes.COMPUTER
          : ProtagonistCharacterTypes.PLAYER;
      this.name = name;
      this.maxItems = maxItems;

    } catch (IOException e) {
      throw new IllegalStateException("An error occured writing the result");
    }

  }

  @Override
  public void go(WorldInterface m) throws IllegalArgumentException {
    if (m == null) {
      throw new IllegalArgumentException("Model cannot be null!");
    }

    m.addCharacter(this.characterType, this.name, this.maxItems, this.spaceName);
  }

  @Override
  public String success() {
    return String.format("%s character, %s, added to the game!", this.characterType, this.name);
  }

}
