package character;

import java.util.List;
import space.Space;

/**
 * An antagonist Character Interface represents an antagonist character in the
 * world.
 */
public interface AntagonistCharacter {

  /**
   * Moves the character to its new space in the world.
   *
   * @throws IllegalStateException If there are no spaces in the path
   */
  public void move() throws IllegalStateException;

  /**
   * Get the current space of the target character.
   *
   * @return The name of the space the target character is in
   */
  public String getCurrentSpace();

  /**
   * Set the path of the target character.
   *
   * @param path The path of the target character
   * @throws IllegalArgumentException If there are no spaces in the path
   */
  public void setPath(List<Space> path) throws IllegalArgumentException;

  /**
   * Take damage from an attack.
   *
   * @param damage The amount of damage being done
   */
  public void takeDamage(int damage);

  /**
   * Get the amount of health the target character has.
   *
   * @return The target characeter's current health
   */
  public int getHealth();

}
