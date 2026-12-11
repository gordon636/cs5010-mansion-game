import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import character.Protagonist;
import character.ProtagonistCharacter;
import character.ProtagonistCharacterTypes;
import item.Item;
import item.SpaceItem;
import org.junit.Test;
import space.Space;
import space.WorldSpace;

/**
 * Protagonist character test class to test implementation of
 * ProtagonistCharacter.
 * 
 */
public class TestProtagonistCharacter {
  private Space defaultStartSpace;
  private Space neighbor;
  private Space notNeighbor;

  /**
   * Constructor for the test protagonist character class.
   */
  public TestProtagonistCharacter() {
    this.defaultStartSpace = new WorldSpace("Helper", 0, 0, 10, 10);
    this.neighbor = new WorldSpace("Neighbor", 11, 0, 20, 20);
    this.notNeighbor = new WorldSpace("Neighbor", 20, 20, 21, 21);
  }

  /**
   * Blank names are invalid.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testInvalidName() {
    new Protagonist("  ", this.defaultStartSpace, 5, ProtagonistCharacterTypes.PLAYER);
  }

  /**
   * null names are invalid.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testNullName() {
    new Protagonist(null, this.defaultStartSpace, 5, ProtagonistCharacterTypes.PLAYER);
  }

  /**
   * null space is invalid.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testNullSpace() {
    new Protagonist("test", null, 5, ProtagonistCharacterTypes.PLAYER);
  }

  /**
   * Max items less than 1 are invalid.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testInvalidMaxItems() {
    new Protagonist("test", this.defaultStartSpace, 0, ProtagonistCharacterTypes.PLAYER);
  }

  /**
   * null character types are invalid.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testNullType() {
    new Protagonist("test", this.defaultStartSpace, 1, null);
  }

  /**
   * Test working constructor.
   */
  @Test
  public void testProtagonistContructor() {
    ProtagonistCharacter newCharacter = new Protagonist("test", this.defaultStartSpace, 1,
        ProtagonistCharacterTypes.PLAYER);

    assertEquals("test", newCharacter.toString());
  }

  /**
   * Test get name.
   */
  @Test
  public void testGetName() {
    ProtagonistCharacter newCharacter = new Protagonist("test", this.defaultStartSpace, 1,
        ProtagonistCharacterTypes.PLAYER);

    assertEquals("test", newCharacter.getName());
  }

  /**
   * Test get max items.
   */
  @Test
  public void testMaxItems() {
    ProtagonistCharacter newCharacter = new Protagonist("test", this.defaultStartSpace, 1,
        ProtagonistCharacterTypes.PLAYER);

    assertEquals(1, newCharacter.getMaxItems());
  }

  /**
   * Test moving to a space that's not a neighbor.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testMoveNotNeighbor() {
    ProtagonistCharacter newCharacter = new Protagonist("test", this.defaultStartSpace, 1,
        ProtagonistCharacterTypes.PLAYER);
    newCharacter.move(this.notNeighbor);
  }

  /**
   * Test moving to a space that is a neighbor.
   */
  @Test
  public void testMoveToNeighbor() {
    ProtagonistCharacter newCharacter = new Protagonist("test", this.defaultStartSpace, 1,
        ProtagonistCharacterTypes.PLAYER);
    this.defaultStartSpace.addNeighbor(this.neighbor);

    this.defaultStartSpace.addProtagonist(newCharacter);
    assertEquals("Helper", newCharacter.getCurrentSpace());
    newCharacter.move(this.neighbor);
    assertEquals("Neighbor", newCharacter.getCurrentSpace());
  }

  /**
   * Test grabbing an item that is not in the space.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testGrabInvalidItem() {
    ProtagonistCharacter newCharacter = new Protagonist("test", this.defaultStartSpace, 1,
        ProtagonistCharacterTypes.PLAYER);
    this.defaultStartSpace.addProtagonist(newCharacter);

    Item item = new SpaceItem("Shoes", 5);
    newCharacter.grabItem(item);
  }

  /**
   * Test grabbing an item when character holding the max number of items already.
   */
  @Test(expected = IllegalStateException.class)
  public void testGrabWithMaxItems() {
    ProtagonistCharacter newCharacter = new Protagonist("test", this.defaultStartSpace, 1,
        ProtagonistCharacterTypes.PLAYER);

    Item item = new SpaceItem("Shoes", 5);
    Item item2 = new SpaceItem("Cleats", 15);
    this.defaultStartSpace.addItem(item);
    this.defaultStartSpace.addItem(item2);

    newCharacter.grabItem(item);
    newCharacter.grabItem(item2);

  }

  /**
   * Test grabbing an item.
   */
  @Test
  public void testGrabItem() {
    ProtagonistCharacter newCharacter = new Protagonist("test", this.defaultStartSpace, 1,
        ProtagonistCharacterTypes.PLAYER);
    Item item = new SpaceItem("Shoes", 5);
    this.defaultStartSpace.addItem(item);

    assertEquals(0, newCharacter.viewItems().size());
    newCharacter.grabItem(item);
    assertEquals(1, newCharacter.viewItems().size());
  }

  /**
   * Test describe character multiple items.
   */
  @Test
  public void testDescriptionMultipleItems() {
    ProtagonistCharacter newCharacter = new Protagonist("test", this.defaultStartSpace, 5,
        ProtagonistCharacterTypes.PLAYER);
    Item item = new SpaceItem("Shoes", 5);
    Item item2 = new SpaceItem("Cleats", 5);

    this.defaultStartSpace.addItem(item);
    this.defaultStartSpace.addItem(item2);

    newCharacter.grabItem(item);
    newCharacter.grabItem(item2);

    assertEquals("test is in Helper holding 2 item(s): [Shoes, Cleats]",
        newCharacter.description());
  }

  /**
   * Test describe character 1 item.
   */
  @Test
  public void testDescription1Item() {
    ProtagonistCharacter newCharacter = new Protagonist("test", this.defaultStartSpace, 1,
        ProtagonistCharacterTypes.PLAYER);
    Item item = new SpaceItem("Shoes", 5);
    this.defaultStartSpace.addItem(item);

    newCharacter.grabItem(item);

    assertEquals("test is in Helper holding 1 item(s): [Shoes]", newCharacter.description());
  }

  /**
   * Test describe character 0 items.
   */
  @Test
  public void testDescription0Items() {
    ProtagonistCharacter newCharacter = new Protagonist("test", this.defaultStartSpace, 1,
        ProtagonistCharacterTypes.PLAYER);

    assertEquals("test is in Helper holding 0 item(s)", newCharacter.description());
  }

  /**
   * Test can view other player.
   */
  @Test
  public void testCanSeeOtherPlayer() {
    this.defaultStartSpace.addNeighbor(this.neighbor);
    this.neighbor.addNeighbor(this.defaultStartSpace);

    ProtagonistCharacter neighboringCharacter = new Protagonist("test2", this.neighbor, 1,
        ProtagonistCharacterTypes.PLAYER);
    ProtagonistCharacter newCharacter = new Protagonist("test", this.defaultStartSpace, 1,
        ProtagonistCharacterTypes.PLAYER);

    this.defaultStartSpace.addProtagonist(newCharacter);
    this.neighbor.addProtagonist(neighboringCharacter);
    assertTrue(neighboringCharacter.canViewPlayer(newCharacter));
  }

  /**
   * Test can't view other player.
   */
  @Test
  public void testCannotSeeOtherPlayer() {
    ProtagonistCharacter newCharacter = new Protagonist("test", this.defaultStartSpace, 1,
        ProtagonistCharacterTypes.PLAYER);
    ProtagonistCharacter otherCharacter = new Protagonist("test2", this.notNeighbor, 1,
        ProtagonistCharacterTypes.PLAYER);

    this.defaultStartSpace.addProtagonist(newCharacter);
    this.notNeighbor.addProtagonist(otherCharacter);
    assertFalse(otherCharacter.canViewPlayer(newCharacter));
  }

  /**
   * Testing equals method.
   */
  @Test
  public void testEquals() {
    ProtagonistCharacter newCharacter = new Protagonist("test", this.defaultStartSpace, 1,
        ProtagonistCharacterTypes.PLAYER);
    ProtagonistCharacter differentCharacter = new Protagonist("different", this.defaultStartSpace,
        1, ProtagonistCharacterTypes.PLAYER);
    ProtagonistCharacter sameCharacter = new Protagonist("test", this.defaultStartSpace, 1,
        ProtagonistCharacterTypes.PLAYER);

    assertTrue(newCharacter.equals(newCharacter));
    assertFalse(newCharacter.equals(differentCharacter));
    assertTrue(newCharacter.equals(sameCharacter));
  }
}
