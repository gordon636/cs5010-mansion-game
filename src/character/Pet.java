package character;

import java.util.List;
import space.Space;

/**
 * A Pet Interface represents a pet in the world.
 */
public interface Pet {

  /**
   * Move the pet to it's next space.
   *
   * @throws IllegalStateException If there are no spaces in the path
   */
  public void move() throws IllegalStateException;

  /**
   * Move the pet to a specific space in the world.
   *
   * @param space The new space for the pet
   * @throws IllegalArgumentException If space is null
   * @throws IllegalArgumentException If the space is not in the world
   */
  public void move(Space space) throws IllegalArgumentException;

  /**
   * Get the current space of the pet.
   *
   * @return The name of the space the pet is in
   */
  public String getCurrentSpace();

  /**
   * Set the path of the pet.
   *
   * @param path The path of the pet
   * @throws IllegalArgumentException If there are no spaces in the path
   */
  public void setPath(List<Space> path) throws IllegalArgumentException;
}
