package character;

import java.util.List;
import java.util.Objects;
import space.Space;

/**
 * Target Character represented by name, health, and currentSpaceIndex.
 *
 */
public class TargetCharacter implements AntagonistCharacter {

  private final String name;
  private int health;
  private Space currentSpace;
  private List<Space> path;

  /**
   * Constructs a Target Character from a name and health value.
   *
   * @param name   The name of the character
   * @param health The starting health of the character
   * @throws IllegalArgumentException If the name is blank or null
   * @throws IllegalArgumentException If health is less than 1
   */
  public TargetCharacter(String name, int health) throws IllegalArgumentException {
    if (name.isBlank() || name == null) {
      throw new IllegalArgumentException("Name cannot be blank or null!");
    }

    if (health < 1) {
      throw new IllegalArgumentException("Character must have at least 1 health!");
    }

    this.name = name;
    this.health = health;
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
  public void takeDamage(int damage) {
    this.health -= damage;
  }

  @Override
  public int getHealth() {
    return this.health;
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
    if (!(o instanceof TargetCharacter)) {
      return false;
    }

    // The successful instanceof check means our cast will succeed:
    TargetCharacter that = (TargetCharacter) o;

    // Make sure the name and health are equal
    return this.name.equals(that.name) && this.health == that.health;
  }

  @Override
  public int hashCode() {
    return Objects.hash(this.name, this.health);
  }

}
