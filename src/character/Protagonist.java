package character;

import item.Item;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import space.Space;

/**
 * A protagonist represented by name, maxItems, currentSpace, items, and
 * playerType.
 */
public class Protagonist implements ProtagonistCharacter {
  protected final String name;
  protected final int maxItems;
  protected Space currentSpace;
  protected List<Item> items;
  protected ProtagonistCharacterTypes characterType;

  /**
   * Constructs a protagonist from a name and health value.
   *
   * @param name          The name of the character
   * @param space         The starting space of the character
   * @param maxItems      The maximum number of items the player can hold
   * @param characterType The type of the character
   * @throws IllegalArgumentException If the name is blank
   * @throws IllegalArgumentException If maxItems is less than 1
   * @throws IllegalArgumentException If the space is null
   * @throws IllegalArgumentException If the character type is null
   */
  public Protagonist(String name, Space space, int maxItems,
      ProtagonistCharacterTypes characterType) throws IllegalArgumentException {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Name cannot be blank!");
    }

    if (maxItems < 1) {
      throw new IllegalArgumentException("Character must be able to hold at least 1 item!");
    }

    if (space == null) {
      throw new IllegalArgumentException("Character space cannot be null!");
    }

    if (characterType == null) {
      throw new IllegalArgumentException("Character type cannot be null!");
    }

    this.name = name;
    this.maxItems = maxItems;
    this.currentSpace = space;
    this.items = new ArrayList<Item>();
    this.characterType = characterType;
  }

  @Override
  public String getName() {
    return this.name;
  }

  @Override
  public int getMaxItems() {
    return this.maxItems;
  }

  @Override
  public void move(Space newSpace) throws IllegalArgumentException {
    List<String> neighbors = this.currentSpace.viewNeighbors();
    if (!neighbors.contains(newSpace.getName())) {
      throw new IllegalArgumentException("%s is not a neighbor of the character's current space!");
    }

    this.currentSpace.removeProtagonist(this);
    this.currentSpace = newSpace;
    this.currentSpace.addProtagonist(this);
  }

  @Override
  public String getCurrentSpace() {
    return this.currentSpace.getName();
  }

  @Override
  public ProtagonistCharacterTypes getCharacterType() {
    return this.characterType;
  }

  @Override
  public void grabItem(Item item) throws IllegalArgumentException, IllegalStateException {
    if (item == null) {
      throw new IllegalStateException("Item cannot be null!");
    }

    if (this.viewItems().size() >= this.maxItems) {
      throw new IllegalStateException("Player already holding their max number of items!");
    }

    if (!this.currentSpace.viewItems().contains(item.getName())) {
      throw new IllegalArgumentException(
          String.format("%s not in %s", item.getName(), this.currentSpace.getName()));

    }

    // Will throw IllegalArgumentException if item is not in the space
    this.currentSpace.removeItem(item);
    this.items.add(item);
  }

  @Override
  public void dropItem(Item item) throws IllegalArgumentException {
    if (item == null) {
      throw new IllegalStateException("Item cannot be null!");
    }

    if (!this.items.contains(item)) {
      throw new IllegalArgumentException(
          String.format("%s not in the player's inventory", item.getName()));
    }

    this.items.remove(item);

  }

  @Override
  public List<String> viewItems() {
    return this.items.stream().map(item -> item.getName()).collect(Collectors.toList());
  }

  @Override
  public String description() {
    StringBuilder description = new StringBuilder();
    description.append(this.name);
    description.append(" is in ");
    description.append(this.currentSpace.getName());
    description.append(" holding ");
    description.append(this.items.size());
    description.append(" item(s)");

    if (this.items.size() > 0) {
      description.append(": ");
      description.append(this.viewItems());
    }

    return description.toString();
  }

  @Override
  public boolean canViewPlayer(ProtagonistCharacter otherCharacter)
      throws IllegalArgumentException, IllegalStateException {
    if (otherCharacter == null) {
      throw new IllegalArgumentException("Other character cannot be null!");
    }

    if (this.currentSpace == null) {
      throw new IllegalStateException("Current character not in a space!");
    }

    if (this.currentSpace.viewNeighbors().contains(otherCharacter.getCurrentSpace())) {
      return true;
    }

    return false;
  }

  @Override
  public String toString() {
    return String.format("%s", this.name);
  }

  @Override
  public boolean equals(Object o) {
    // Pointer equality:
    if (this == o) { // backward compatibility with default equals
      return true;
    }

    // If o isn't the right class then it can't be equal:
    if (!(o instanceof Protagonist)) {
      return false;
    }

    // The successful instanceof check means our cast will succeed:
    Protagonist that = (Protagonist) o;

    // Make sure the name and health are equal
    return this.name.equals(that.name) && this.maxItems == that.maxItems
        && this.characterType == that.characterType;
  }

  @Override
  public int hashCode() {
    return Objects.hash(this.name, this.maxItems, this.characterType);
  }

}
