package item;

/**
 * An Item represents an item in the world. Classes that implement this
 * interface will vary depending upon the type of item they are creating.
 */
public interface Item {

  /**
   * Get the name of the item.
   *
   * @return The name of the item
   */
  public String getName();

  /**
   * Get the strength of the item.
   *
   * @return The strength of the item
   */
  public int getStrength();
}
