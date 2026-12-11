package item;

import java.util.Objects;

/**
 * Space Item represented by a name and strength.
 *
 */
public class SpaceItem implements Item {

  private final String name;
  private final int strength;

  /**
   * Constructs a Space Item with a name and strength.
   *
   * @param name     The name of the item
   * @param strength The strength of the item
   * @throws IllegalArgumentException If name is blank
   * @throws IllegalArgumentException If strength is negative
   */
  public SpaceItem(String name, int strength) throws IllegalArgumentException {

    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Name cannot be blank!");
    }

    if (strength < 0) {
      throw new IllegalArgumentException("Strength of an item cannot be negative!");
    }

    this.name = name;
    this.strength = strength;

  }

  @Override
  public String getName() {
    return this.name;
  }

  @Override
  public int getStrength() {
    return this.strength;
  }

  @Override
  public String toString() {
    return this.name;
  }

  @Override
  public boolean equals(Object o) {
    // Pointer equality:
    if (this == o) { // backward compatibility with default equals
      return true;
    }

    // If o isn't the right class then it can't be equal:
    if (!(o instanceof SpaceItem)) {
      return false;
    }

    // The successful instanceof check means our cast will succeed:
    SpaceItem that = (SpaceItem) o;

    // Make sure the name and strength are equal
    return this.name.equals(that.name) && this.strength == that.strength;
  }

  @Override
  public int hashCode() {
    return Objects.hash(this.name, this.strength);
  }

}
