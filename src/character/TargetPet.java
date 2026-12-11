package character;

import java.util.List;
import java.util.Objects;
import space.Space;

/**
 * Target Pet represented by name and it's current Space.
 *
 */
public class TargetPet implements Pet {
  private String name;
  private Space currentSpace;
  private List<Space> path;

  /**
   * Constructor to create an instance of a target pet by name and it's current
   * space.
   *
   * @param name The name of the pet.
   * @throws IllegalArgumentException If name is null or blank
   */
  public TargetPet(String name) throws IllegalArgumentException {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("The pet must have a name!");
    }

    this.name = name;
  }

  @Override
  public void move() throws IllegalStateException {
    if (this.path == null || this.path.size() == 0) {
      throw new IllegalStateException("Path must have at least 1 space to move!");
    }
    int i = 0;
    for (Space space : this.path) {
      if (this.currentSpace.equals(space)) {
        this.currentSpace = this.path.get((i + 1) % this.path.size());
        return;
      }
      i++;
    }
  }

  @Override
  public void move(Space space) throws IllegalArgumentException {
    if (space == null) {
      throw new IllegalArgumentException("New space cannot be null");
    }

    this.currentSpace = space;
  }

  @Override
  public String getCurrentSpace() {
    return this.currentSpace.getName();
  }

  @Override
  public void setPath(List<Space> path) throws IllegalArgumentException {
    if (path.size() == 0) {
      throw new IllegalArgumentException("Path must have at least 1 space!");
    }
    this.path = path;
    this.currentSpace = path.get(0);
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
    if (!(o instanceof TargetPet)) {
      return false;
    }

    // The successful instanceof check means our cast will succeed:
    TargetPet that = (TargetPet) o;

    // Make sure the names are equals
    return this.name.equals(that.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(this.name);
  }

}
