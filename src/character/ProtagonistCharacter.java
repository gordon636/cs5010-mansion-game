package character;

import item.Item;
import java.util.List;
import space.Space;

/**
 * A protagonist Character Interface represents a protagonist character in the
 * world. Classes the implement this interface will vary depending on what type
 * of protagnost character they are.
 */
public interface ProtagonistCharacter {

  /**
   * Get the character's name.
   *
   * @return The name of the character
   */
  public String getName();

  /**
   * Get the max number of items a player can carry.
   *
   * @return The max number of items the character can carry
   */
  public int getMaxItems();

  /**
   * Moves the character to its new space in the world.
   *
   * @param newSpace The character's new space in the world
   * @throw IllegalArgumentException If the new space is not a neighbor of the
   *        current one
   */
  public void move(Space newSpace) throws IllegalArgumentException;

  /**
   * Get the name of the current space the character is in.
   *
   * @return The characeter's current space's name in the world
   */
  public String getCurrentSpace();

  /**
   * Get the type of character.
   *
   * @return The type of character
   */
  public ProtagonistCharacterTypes getCharacterType();

  /**
   * Pick up an item.
   *
   * @param item The item for the player to pick up
   * @throws IllegalArgumentException If the item is null
   * @throws IllegalArgumentException If the item being picked up is not in the
   *                                  space the character is in
   * @throws IllegalStateException    If the player already is holding the max
   *                                  number of items they can hold
   */
  public void grabItem(Item item) throws IllegalArgumentException, IllegalStateException;

  /**
   * Drop an item.
   *
   * @param item The item being dropped
   * @throws IllegalArgumentException If the item is null
   * @throws IllegalArgumentException If the item being picked up is not in the
   *                                  character's inventory
   */
  public void dropItem(Item item) throws IllegalArgumentException;

  /**
   * View the items a player is holding.
   *
   * @return List of the names of the items a player is holding
   */
  public List<String> viewItems();

  /**
   * Get the description of the character. Includes what space they are in and
   * what items they are carrying.
   *
   * @return The description of a character
   */
  public String description();

  /**
   * Determine whether the current player can see another player.
   *
   * @param otherCharacter The character we want to try to view.
   * @throws IllegalArgumentException If otherCharacter is null
   * @throws IllegalStateException    If the current character is not in a space
   */
  public boolean canViewPlayer(ProtagonistCharacter otherCharacter)
      throws IllegalArgumentException, IllegalStateException;

}
