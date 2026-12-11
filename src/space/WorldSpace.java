package space;

import character.ProtagonistCharacter;
import item.Item;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * A World Space represented by a name, upperRow, lowerRow, leftColumn, and
 * rightColumn.
 *
 */
public class WorldSpace implements Space {

  private final String name;
  private final int upperRow;
  private final int lowerRow;
  private final int leftColumn;
  private final int rightColumn;
  private final List<Space> neighbors;
  private final List<Item> items;
  private List<ProtagonistCharacter> protagonists;

  /**
   * Constructs a WorldSpace using a name, upperRow, lowerRow, leftColumn, and
   * rightColumn.
   *
   * @param name        The name of the space
   * @param upperRow    The upper row of the space
   * @param lowerRow    The lower row of the space
   * @param leftColumn  The left column of the space
   * @param rightColumn The right column of the space
   * @throws IllegalArgumentException If the name is blank
   * @throws IllegalArgumentException If any of the rows or columns are negative
   */
  public WorldSpace(String name, int upperRow, int lowerRow, int leftColumn, int rightColumn)
      throws IllegalArgumentException {

    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Name cannot be blank!");
    }

    if (upperRow < 0 || lowerRow < 0 || leftColumn < 0 || rightColumn < 0) {
      throw new IllegalArgumentException("Rows and columns cannot be less than 0!");
    }

    this.name = name;
    this.upperRow = upperRow;
    this.lowerRow = lowerRow;
    this.leftColumn = leftColumn;
    this.rightColumn = rightColumn;
    this.neighbors = new ArrayList<Space>();
    this.items = new ArrayList<Item>();
    this.protagonists = new ArrayList<ProtagonistCharacter>();
  }

  @Override
  public Point getUpperLeftCorner() {
    return new Point(leftColumn, upperRow);
  }

  @Override
  public Point getLowerRightCorner() {
    return new Point(rightColumn, lowerRow);

  }

  @Override
  public String getName() {
    return this.name;
  }

  @Override
  public void addNeighbor(Space space) throws IllegalArgumentException {
    if (space == null) {
      throw new IllegalArgumentException("Space cannot be null");
    }
    this.neighbors.add(space);
  }

  @Override
  public List<String> viewNeighbors() {
    List<String> neighborNames = new ArrayList<String>();
    for (Space neighbor : this.neighbors) {
      neighborNames.add(neighbor.getName());
    }
    return neighborNames;
  }

  @Override
  public void addItem(Item item) throws IllegalArgumentException {
    if (item == null) {
      throw new IllegalArgumentException("Item cannot be null");
    }
    this.items.add(item);
  }

  @Override
  public void removeItem(Item item) throws IllegalArgumentException {
    if (!this.items.contains(item)) {
      throw new IllegalArgumentException(String.format("%s not in space", item.getName()));
    }
    this.items.remove(item);
  }

  @Override
  public List<String> viewItems() {
    List<String> itemNames = new ArrayList<String>();
    for (Item item : this.items) {
      itemNames.add(item.getName());
    }
    return itemNames;
  }

  @Override
  public void addProtagonist(ProtagonistCharacter character) throws IllegalArgumentException {
    if (character == null) {
      throw new IllegalArgumentException("Character cannot be null");
    }
    this.protagonists.add(character);
  }

  @Override
  public void removeProtagonist(ProtagonistCharacter character) throws IllegalArgumentException {
    if (!this.protagonists.contains(character)) {
      throw new IllegalArgumentException(String.format("%s not in space", character.getName()));
    }
    this.protagonists.remove(character);
  }

  @Override
  public List<String> viewProtagonists() {
    return this.protagonists.stream().map(protagonist -> protagonist.getName())
        .collect(Collectors.toList());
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
    if (!(o instanceof WorldSpace)) {
      return false;
    }

    // The successful instanceof check means our cast will succeed:
    WorldSpace that = (WorldSpace) o;

    // Make sure the name and all the dimensions are equal
    return this.name.equals(that.name) && this.leftColumn == that.leftColumn
        && this.rightColumn == that.rightColumn && this.upperRow == that.upperRow
        && this.lowerRow == that.lowerRow;
  }

  @Override
  public int hashCode() {
    return Objects.hash(this.name, this.leftColumn, this.rightColumn, this.upperRow, this.lowerRow);
  }

}
