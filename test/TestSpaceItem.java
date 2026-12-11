import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import item.Item;
import item.SpaceItem;
import org.junit.Test;

/**
 * Space Item test class to test implementation of Space Item.
 * 
 */
public class TestSpaceItem {
  /**
   * Test to ensure invalid names are not allowed. Any time a name is blank it is
   * invalid.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testInvalidName() {
    new SpaceItem("  ", 100);
  }

  /**
   * Test to ensure invalid strength values are not allowed. Any time a strength
   * value is negative.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testInvalidStrength() {
    new SpaceItem("Basketball", -100);
  }

  /**
   * Test for valid constructor.
   */
  @Test
  public void testValidSpaceItem() {
    Item spaceItem = new SpaceItem("Basketball", 10);

    assertEquals("Basketball", spaceItem.toString());
  }

  /**
   * Test getName method.
   */
  @Test
  public void testgetName() {
    Item spaceItem = new SpaceItem("Basketball", 10);

    assertEquals("Basketball", spaceItem.getName());
  }

  /**
   * Testing equals method.
   */
  @Test
  public void testEquals() {
    Item spaceItem = new SpaceItem("Basketball", 100);
    Item spaceItem2 = new SpaceItem("Basketball", 200);
    Item spaceItem3 = new SpaceItem("Basketball", 100);

    assertTrue(spaceItem.equals(spaceItem));
    assertFalse(spaceItem.equals(spaceItem2));
    assertTrue(spaceItem.equals(spaceItem3));
  }

}
