import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import character.AntagonistCharacter;
import character.TargetCharacter;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import space.Space;
import space.WorldSpace;

/**
 * Target Character test class to test implementation of Target Character.
 * 
 */
public class TestTargetCharacter {
  private Space space1;
  private Space space2;
  private Space space3;
  private List<Space> path;

  /**
   * Constructor to set up so test data for the test target character class.
   */
  public TestTargetCharacter() {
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
    new TargetCharacter("  ", 100);
  }

  /**
   * Test to ensure invalid health values are not allowed. Any time a health value
   * is negative.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testInvalidHealth() {
    new TargetCharacter("Lucky", -100);
  }

  /**
   * Test to make sure we can't move without a path.
   */
  @Test(expected = IllegalStateException.class)
  public void testInvalidMove() {
    AntagonistCharacter targetCharacter = new TargetCharacter("Lucky", 100);
    targetCharacter.move();
  }

  /**
   * Test for valid constructor.
   */
  @Test
  public void testValidCharacter() {
    AntagonistCharacter targetCharacter = new TargetCharacter("Lucky", 100);

    assertEquals("Lucky", targetCharacter.toString());
  }

  /**
   * Testing equals method.
   */
  @Test
  public void testEquals() {
    AntagonistCharacter targetCharacter = new TargetCharacter("Lucky", 100);
    AntagonistCharacter targetCharacter2 = new TargetCharacter("Lucky", 200);
    AntagonistCharacter targetCharacter3 = new TargetCharacter("Lucky", 100);

    assertTrue(targetCharacter.equals(targetCharacter));
    assertFalse(targetCharacter.equals(targetCharacter2));
    assertTrue(targetCharacter.equals(targetCharacter3));
  }

  /**
   * Testing move method when the character is not at the last space.
   */
  @Test
  public void testMoveNonLastSpace() {
    AntagonistCharacter targetCharacter = new TargetCharacter("Lucky", 100);
    targetCharacter.setPath(this.path);

    targetCharacter.move();

    assertEquals("Space2", targetCharacter.getCurrentSpace());

  }

  /**
   * Testing move method when the character is at the last space.
   */
  @Test
  public void testMoveLastSpace() {
    AntagonistCharacter targetCharacter = new TargetCharacter("Lucky", 100);
    targetCharacter.setPath(this.path);

    for (int i = 0; i < 3; i++) {
      targetCharacter.move();
    }
    assertEquals("Space1", targetCharacter.getCurrentSpace());

  }

  /**
   * Testing set path.
   */
  @Test
  public void testSetPath() {
    AntagonistCharacter targetCharacter = new TargetCharacter("Lucky", 100);
    targetCharacter.setPath(this.path);
    assertEquals("Space1", targetCharacter.getCurrentSpace());
  }

}
