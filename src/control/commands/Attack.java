package control.commands;

import control.WorldCommand;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import world.WorldInterface;

/**
 * Represents the command used to attack the target character.
 *
 */
public class Attack implements WorldCommand {
  private Scanner scan;
  private Appendable out;
  private String weapon;
  private boolean successfulAttack;

  /**
   * Generate an attack command from the name of the item the character is
   * attacking with. If they have no items, they will attempt an eye poke.
   *
   * @param scan A scanner object to read input from the user
   * @param out  An appendable to show output
   * @throws IllegalArgumentException If scan is null
   * @throws IllegalArgumentException If out is null
   */
  public Attack(Scanner scan, Appendable out)
      throws IllegalArgumentException, IllegalStateException {

    if (scan == null) {
      throw new IllegalArgumentException("Scan cannot be null!");
    }

    if (out == null) {
      throw new IllegalArgumentException("out cannot be null!");
    }

    this.out = out;
    this.scan = scan;

  }

  @Override
  public void go(WorldInterface m) throws IllegalArgumentException, IllegalStateException {
    if (m == null) {
      throw new IllegalArgumentException("Model cannot be null!");
    }

    List<String> weapons = m.getCurrentCharacterItems();

    try {
      if (weapons.size() == 0) {
        this.weapon = null;
        this.out.append("Not holding any weapons, attempting an eye poke!\n");
        this.successfulAttack = m.attack(this.weapon);
        return;
      }

      String choosenWeapon;
      while (this.weapon == null) {
        this.out
            .append(String.format("Which weapon will you attack with?  Options: %s\n", weapons));

        this.scan.nextLine();
        choosenWeapon = this.scan.nextLine();

        boolean found = false;
        for (String weapon : weapons) {
          if (weapon.equalsIgnoreCase(choosenWeapon)) {
            found = true;
            break;
          }
        }
        if (found) {
          this.weapon = choosenWeapon;
        } else {
          this.out.append("Invalid weapon, please choose another!\n");

        }
      }

      this.successfulAttack = m.attack(this.weapon);
    } catch (IOException e) {
      throw new IllegalStateException("An error occured writing the result");
    }

  }

  @Override
  public String success() {
    String weaponString = this.weapon != null ? this.weapon.toString() : "an eye poke";
    if (this.successfulAttack) {
      return String.format("You successfully attacked the target character with %s!", weaponString);
    }
    return String.format(
        "You were seen trying to attack the target character with %s.  The attack failed!",
        weaponString);
  }

}
