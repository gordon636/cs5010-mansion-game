import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import character.Pet;
import character.TargetPet;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import space.Space;
import space.WorldSpace;

/**
 * Target Pet test class to test implementation of Target Pet.
 * 
 */
public class TestPet {
  private Space space1;
  private Space space2;
  private Space space3;
  private List<Space> path;

  /**
   * Constructor to set up so test data for the test target pet class.
   */
  public TestPet() {
    this.space1 = new WorldSpace("Space1", 0, 1, 0, 1);
    this.space2 = new WorldSpace("Space2", 1, 2, 1, 2);
    this.space3 = new WorldSpace("Space3", 2, 3, 2, 3);

    this.path = new ArrayList<Space>();
    this.path.add(this.space1);
    this.path.add(this.space2);
    this.path.add(this.space3);
  }

  /**
   * Test to ensure invalid names are not allowed. Any time a name is blank it is
   * invalid.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testInvalidName() {
    new TargetPet("  ");
  }

  /**
   * Test to ensure invalid names are not allowed. Any time a name is null it is
   * invalid.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testInvalidNullName() {
    new TargetPet(null);
  }

  /**
   * Test to make sure we can't move without a path.
   */
  @Test(expected = IllegalStateException.class)
  public void testInvalidMove() {
    Pet pet = new TargetPet("Fortune");
    pet.move();
  }

  /**
   * Test for valid constructor.
   */
  @Test
  public void testValidPet() {
    Pet pet = new TargetPet("Fortune");

    assertEquals("Fortune", pet.toString());
  }

  /**
   * Testing equals method.
   */
  @Test
  public void testEquals() {
    Pet pet1 = new TargetPet("Fortune");
    Pet pet2 = new TargetPet("Not Fortunue");
    Pet pet3 = new TargetPet("Fortune");

    assertTrue(pet1.equals(pet3));
    assertFalse(pet1.equals(pet2));
    assertTrue(pet1.equals(pet1));
  }

  /**
   * Testing move method when the character is not at the last space.
   */
  @Test
  public void testMoveNonLastSpace() {
    Pet pet1 = new TargetPet("Fortune");
    pet1.setPath(this.path);
    pet1.move();

    assertEquals("Space2", pet1.getCurrentSpace());

  }

  /**
   * Testing move method when the pet is in the last space.
   */
  @Test
  public void testMoveLastSpace() {
    Pet pet = new TargetPet("Fortune");
    pet.setPath(this.path);

    for (int i = 0; i < 3; i++) {
      pet.move();
    }
    assertEquals("Space1", pet.getCurrentSpace());
  }

  /**
   * Test to make sure we can't move to null space.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testNullMove() {
    Pet pet = new TargetPet("Fortune");
    pet.setPath(this.path);
    pet.move(null);
  }

  /**
   * Testing set path.
   */
  @Test
  public void testSetPath() {
    Pet pet = new TargetPet("Fortune");
    pet.setPath(this.path);
    assertEquals("Space1", pet.getCurrentSpace());
  }

}
