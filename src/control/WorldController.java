package control;

import world.WorldInterface;

/**
 * Represents a Controller for World: handle user and computer moves by
 * executing them using the model; convey move outcomes to the user in some
 * form.
 */
public interface WorldController {

  /**
   * Execute a single game given a world Model. When the game is over, the
   * playGame method ends.
   *
   * @param m a non-null world Model
   * @throws IllegalArgumentException if m is null
   */
  void playGame(WorldInterface m) throws IllegalArgumentException;
}
