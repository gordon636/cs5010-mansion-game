package space;

import character.ProtagonistCharacter;
import item.Item;
import java.awt.Point;
import java.util.List;

/**
 * A Space represents a board space in the world. Classes that implement this
 * interface will vary depending upon the type of space they are creating.
 */
public interface Space {

  /**
   * Get the upper left corner of the space.
   *
   * @return The upper left corner of the space
   */
  public Point getUpperLeftCorner();

  /**
   * Get the lower right corner of the space.
   *
   * @return The lower right corner of the space
   */
  public Point getLowerRightCorner();

  /**
   * Get the name of the space.
   *
   * @return The name of the space
   */
  public String getName();

  /**
   * Add a neighbor of a space.
   *
   * @param space The new neighbor of the space.
   * @throws IllegalArgumentException If space is null.
   */
  public void addNeighbor(Space space) throws IllegalArgumentException;

  /**
   * View the neighbors of the space.
   *
   * @return All the names of the neighbors of the space
   */
  public List<String> viewNeighbors();

  /**
   * Add an item to the space.
   *
   * @param item The item being added to the space
   * @throws IllegalArgumentException If item is null.
   */
  public void addItem(Item item) throws IllegalArgumentException;

  /**
   * Remove an item from the space.
   *
   * @param item The item being removed from the space
   * @throws IllegalArgumentException If the item doesn't exist in the space
   */
  public void removeItem(Item item) throws IllegalArgumentException;

  /**
   * View all the items in a space.
   *
   * @return The names of the items in a space
   */
  public List<String> viewItems();

  /**
   * Add a character to the space.
   *
   * @param character The character to add
   * @throws IllegalArgumentException If character is null.
   */
  public void addProtagonist(ProtagonistCharacter character) throws IllegalArgumentException;

  /**
   * Remove a character from the space.
   *
   * @param character The character to remove
   * @throws IllegalArgumentException If the character isn't in the space
   */
  public void removeProtagonist(ProtagonistCharacter character) throws IllegalArgumentException;

  /**
   * View all characters in a space.
   *
   * @return The names of all the protagonist characters in the space.
   */
  public List<String> viewProtagonists();

}
