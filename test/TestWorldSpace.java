import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import character.Protagonist;
import character.ProtagonistCharacter;
import character.ProtagonistCharacterTypes;
import item.Item;
import item.SpaceItem;
import java.awt.Point;
import java.util.List;
import org.junit.Test;
import space.Space;
import space.WorldSpace;

/**
 * World Space test class to test implementation of World Space.
 * 
 */
public class TestWorldSpace {

  /**
   * Test to ensure invalid names are not allowed. Any time a name is blank it is
   * invalid.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testInvalidName() {
    new WorldSpace("  ", 0, 0, 10, 10);
  }

  /**
   * Test to ensure negative upper row values are not allowed.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testInvalidUpperRow() {
    new WorldSpace("Court", -100, 0, 10, 10);
  }

  /**
   * Test to ensure negative lower row values are not allowed.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testInvalidLowerRow() {
    new WorldSpace("Court", 0, -100, 10, 10);
  }

  /**
   * Test to ensure negative left column values are not allowed.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testInvalidLeftCol() {
    new WorldSpace("Court", 0, 0, -10, 10);
  }

  /**
   * Test to ensure negative right column values are not allowed.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testInvalidRightCol() {
    new WorldSpace("Court", 0, 0, 10, -10);
  }

  /**
   * Test to ensure valid spaces can be created.
   */
  @Test
  public void testValidSpace() {
    Space space = new WorldSpace("Court", 0, 0, 10, 10);

    assertEquals("Court", space.toString());
  }

  /**
   * Test to make sure getUpperLeftCorner works.
   */
  @Test
  public void testGetUpperLeftCorner() {
    Space space = new WorldSpace("Court", 0, 10, 0, 10);

    assertEquals(new Point(0, 0), space.getUpperLeftCorner());
  }

  /**
   * Test to make sure getLowerRightCorner works.
   */
  @Test
  public void testGetLowerRightCorner() {
    Space space = new WorldSpace("Court", 0, 10, 0, 10);

    assertEquals(new Point(10, 10), space.getLowerRightCorner());
  }

  /**
   * Test to make sure getName works.
   */
  @Test
  public void testGetName() {
    Space space = new WorldSpace("Court", 0, 10, 0, 10);

    assertEquals("Court", space.getName());
  }

  /**
   * Test to make sure add and view items is working with no items.
   */
  @Test
  public void testNoItems() {
    Space space = new WorldSpace("Court", 0, 10, 0, 10);

    List<String> items = space.viewItems();

    assertEquals(0, items.size());
  }

  /**
   * Test to make sure add and view items is working with one items.
   */
  @Test
  public void testOneItems() {
    Space space = new WorldSpace("Court", 0, 10, 0, 10);

    Item item1 = new SpaceItem("Basketball", 10);

    space.addItem(item1);

    List<String> items = space.viewItems();

    assertEquals(1, items.size());
  }

  /**
   * Test to make sure add and view items is working with multiple items.
   */
  @Test
  public void testItems() {
    Space space = new WorldSpace("Court", 0, 10, 0, 10);

    Item item1 = new SpaceItem("Basketball", 10);
    Item item2 = new SpaceItem("Whistle", 15);
    Item item3 = new SpaceItem("Hoop", 100);

    space.addItem(item1);
    space.addItem(item2);
    space.addItem(item3);

    List<String> items = space.viewItems();

    assertEquals(3, items.size());

    assertEquals("Whistle", items.get(1));

  }

  /**
   * Test remove item if item name not in space.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testBadRemoveItem() {
    Space space = new WorldSpace("Court", 0, 10, 0, 10);

    Item item1 = new SpaceItem("Basketball", 10);

    space.removeItem(item1);
  }

  /**
   * Test remove item.
   */
  @Test
  public void testRemoveItem() {
    Space space = new WorldSpace("Court", 0, 10, 0, 10);

    Item item1 = new SpaceItem("Basketball", 10);
    space.addItem(item1);
    assertEquals(1, space.viewItems().size());

    space.removeItem(item1);
    assertEquals(0, space.viewItems().size());
  }

  /**
   * Test add protagonist character.
   */
  @Test
  public void testAddProtagonist() {
    Space space = new WorldSpace("Court", 0, 10, 0, 10);

    ProtagonistCharacter character = new Protagonist("test", space, 10,
        ProtagonistCharacterTypes.PLAYER);
    ProtagonistCharacter computer = new Protagonist("comp", space, 10,
        ProtagonistCharacterTypes.COMPUTER);

    space.addProtagonist(character);
    space.addProtagonist(computer);

    assertEquals(2, space.viewProtagonists().size());

  }

  /**
   * Test remove protagonist character with error.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testBadRemoveProtagonist() {
    Space space = new WorldSpace("Court", 0, 10, 0, 10);

    ProtagonistCharacter character = new Protagonist("test", space, 10,
        ProtagonistCharacterTypes.PLAYER);

    space.removeProtagonist(character);
  }

  /**
   * Test remove protagonist character.
   */
  @Test
  public void testRemoveProtagonist() {
    Space space = new WorldSpace("Court", 0, 10, 0, 10);

    ProtagonistCharacter character = new Protagonist("test", space, 10,
        ProtagonistCharacterTypes.PLAYER);
    ProtagonistCharacter computer = new Protagonist("comp", space, 10,
        ProtagonistCharacterTypes.COMPUTER);

    space.addProtagonist(character);
    space.addProtagonist(computer);

    assertEquals(2, space.viewProtagonists().size());

    space.removeProtagonist(character);
    assertEquals(1, space.viewProtagonists().size());

  }

  /**
   * Test add neighbor to a space.
   */
  @Test
  public void testAddNeighbor() {
    Space court = new WorldSpace("Court", 12, 21, 11, 20);
    Space gym = new WorldSpace("Gym", 16, 21, 21, 28);

    court.addNeighbor(gym);

    assertEquals(1, court.viewNeighbors().size());
  }

  /**
   * Test view 0 neighbors.
   */
  @Test
  public void testViewNoNeighbor() {
    Space court = new WorldSpace("Court", 12, 21, 11, 20);

    assertEquals(0, court.viewNeighbors().size());
  }

  /**
   * Test view 1 neighbor.
   */
  @Test
  public void testViewOnewNeighbor() {
    Space court = new WorldSpace("Court", 12, 21, 11, 20);
    Space gym = new WorldSpace("Gym", 16, 21, 21, 28);

    court.addNeighbor(gym);

    assertEquals(1, court.viewNeighbors().size());
  }

  /**
   * Test view 0 neighbors.
   */
  @Test
  public void testViewMultipleNeighbor() {
    Space court = new WorldSpace("Court", 12, 21, 11, 20);
    Space gym = new WorldSpace("Gym", 16, 21, 21, 28);
    Space lockerRoom = new WorldSpace("Locker Room", 16, 21, 10, 20);

    court.addNeighbor(gym);
    court.addNeighbor(lockerRoom);

    assertEquals(2, court.viewNeighbors().size());
  }

  /**
   * Testing equals method.
   */
  @Test
  public void testEquals() {
    Space court = new WorldSpace("Court", 12, 21, 11, 20);
    Space gym = new WorldSpace("Gym", 16, 21, 21, 28);
    Space court2 = new WorldSpace("Court", 12, 21, 11, 20);

    assertTrue(court.equals(court));
    assertFalse(court.equals(gym));
    assertTrue(court.equals(court2));
  }

}
