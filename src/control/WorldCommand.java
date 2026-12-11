package control;

import world.WorldInterface;

/**
 * A World Command interface represents commands know by the world. Classes that
 * implement this interface will vary depending upon the type of action they are
 * taking in the world.
 */
public interface WorldCommand {

  /**
   * Starting point for the controller.
   *
   * @param m the model to use
   * @throws IllegalArgumentException If m is null
   * @throws IllegalStateException    If there is an error writing the output
   */
  void go(WorldInterface m) throws IllegalArgumentException, IllegalStateException;

  /**
   * Shows success message when command completes successfully.
   *
   * @return Success message
   */
  String success();
}
