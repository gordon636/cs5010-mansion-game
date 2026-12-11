package control.commands;

import control.WorldCommand;
import world.WorldInterface;

/**
 * Represents the command used to look around the world.
 *
 */
public class LookAround implements WorldCommand {
  private String spaceInformation;

  /**
   * Generate a look around command.
   *
   */
  public LookAround() {
  }

  @Override
  public void go(WorldInterface m) throws IllegalArgumentException {
    if (m == null) {
      throw new IllegalArgumentException("Model cannot be null!");
    }

    this.spaceInformation = m.lookAround();
  }

  @Override
  public String success() {
    return this.spaceInformation;
  }

}
