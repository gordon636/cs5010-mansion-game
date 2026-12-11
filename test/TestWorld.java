import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import character.ProtagonistCharacterTypes;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import world.World;
import world.WorldInterface;

/**
 * Test World class to test the functionality of the World class.
 *
 */
public class TestWorld {
  private final String worldString;
  private final String worldString2;
  private final String worldString3;
  private final String duplicateItemWorld;
  private final String overlappingSpaces;
  private final String outOfBoundsSpace;
  private final String duplicateNameSpace;
  private final String noNeighborSpace;
  private final String weakCharacter;

  /**
   * Constructor for world test class.
   */
  public TestWorld() {
    this.worldString = "36 30 Doctor Lucky's Mansion\n" + "50 Doctor Lucky\n" + "Fortune the cat\n"
        + "21\n" + "22 19 23 26 Armory\n" + "16 21 21 28 Billiard Room\n"
        + "28  0 35  5 Carriage House\n" + "12 11 21 20 Dining Hall\n"
        + "22 13 25 18 Drawing Room\n" + "26 13 27 18 Foyer\n" + "28 26 35 29 Green House\n"
        + "30 20 35 25 Hedge Maze\n" + "16  3 21 10 Kitchen\n" + " 0  3  5  8 Lancaster Room\n"
        + " 4 23  9 28 Library\n" + " 2  9  7 14 Lilac Room\n" + " 2 15  7 22 Master Suite\n"
        + " 0 23  3 28 Nursery\n" + "10  5 15 10 Parlor\n" + "28 12 35 19 Piazza\n"
        + " 6  3  9  8 Servants' Quarters\n" + " 8 11 11 20 Tennessee Room\n"
        + "10 21 15 26 Trophy Room\n" + "22  5 23 12 Wine Cellar\n" + "30  6 35 11 Winter Garden\n"
        + "20\n" + "8 3 Crepe Pan\n" + "4 2 Letter Opener\n" + "12 2 Shoe Horn\n"
        + "8 3 Sharp Knife\n" + "0 3 Revolver\n" + "15 3 Civil War Cannon\n" + "2 10 Chain Saw\n"
        + "16 2 Broom Stick\n" + "1 2 Billiard Cue\n" + "19 2 Rat Poison\n" + "6 2 Trowel\n"
        + "2 4 Big Red Hammer\n" + "6 2 Pinking Shears\n" + "18 3 Duck Decoy\n" + "13 2 Bad Cream\n"
        + "18 2 Monkey Hand\n" + "11 2 Tight Hat\n" + "19 2 Piece of Rope\n" + "9 3 Silken Cord\n"
        + "7 2 Loud Noise";

    this.worldString2 = "40 30 Doctor Lucky's Mansion\n" + "50 Doctor Lucky\n" + "Fortune the cat\n"
        + "21\n" + "22 19 23 26 Armory\n" + "16 21 21 28 Billiard Room\n"
        + "28  0 35  5 Carriage House\n" + "12 11 21 20 Dining Hall\n"
        + "22 13 25 18 Drawing Room\n" + "26 13 27 18 Foyer\n" + "28 26 35 29 Green House\n"
        + "30 20 35 25 Hedge Maze\n" + "16  3 21 10 Kitchen\n" + " 0  3  5  8 Lancaster Room\n"
        + " 4 23  9 28 Library\n" + " 2  9  7 14 Lilac Room\n" + " 2 15  7 22 Master Suite\n"
        + " 0 23  3 28 Nursery\n" + "10  5 15 10 Parlor\n" + "28 12 35 19 Piazza\n"
        + " 6  3  9  8 Servants' Quarters\n" + " 8 11 11 20 Tennessee Room\n"
        + "10 21 15 26 Trophy Room\n" + "22  5 23 12 Wine Cellar\n" + "30  6 35 11 Winter Garden\n"
        + "20\n" + "8 3 Crepe Pan\n" + "4 2 Letter Opener\n" + "12 2 Shoe Horn\n"
        + "8 3 Sharp Knife\n" + "0 3 Revolver\n" + "15 3 Civil War Cannon\n" + "2 4 Chain Saw\n"
        + "16 2 Broom Stick\n" + "1 2 Billiard Cue\n" + "19 2 Rat Poison\n" + "6 2 Trowel\n"
        + "2 4 Big Red Hammer\n" + "6 2 Pinking Shears\n" + "18 3 Duck Decoy\n" + "13 2 Bad Cream\n"
        + "18 2 Monkey Hand\n" + "11 2 Tight Hat\n" + "19 2 Piece of Rope\n" + "9 3 Silken Cord\n"
        + "7 2 Loud Noise";

    // Same as worldString1 - for testing equals
    this.worldString3 = "36 30 Doctor Lucky's Mansion\n" + "50 Doctor Lucky\n" + "Fortune the cat\n"
        + "21\n" + "22 19 23 26 Armory\n" + "16 21 21 28 Billiard Room\n"
        + "28  0 35  5 Carriage House\n" + "12 11 21 20 Dining Hall\n"
        + "22 13 25 18 Drawing Room\n" + "26 13 27 18 Foyer\n" + "28 26 35 29 Green House\n"
        + "30 20 35 25 Hedge Maze\n" + "16  3 21 10 Kitchen\n" + " 0  3  5  8 Lancaster Room\n"
        + " 4 23  9 28 Library\n" + " 2  9  7 14 Lilac Room\n" + " 2 15  7 22 Master Suite\n"
        + " 0 23  3 28 Nursery\n" + "10  5 15 10 Parlor\n" + "28 12 35 19 Piazza\n"
        + " 6  3  9  8 Servants' Quarters\n" + " 8 11 11 20 Tennessee Room\n"
        + "10 21 15 26 Trophy Room\n" + "22  5 23 12 Wine Cellar\n" + "30  6 35 11 Winter Garden\n"
        + "20\n" + "8 3 Crepe Pan\n" + "4 2 Letter Opener\n" + "12 2 Shoe Horn\n"
        + "8 3 Sharp Knife\n" + "0 3 Revolver\n" + "15 3 Civil War Cannon\n" + "2 4 Chain Saw\n"
        + "16 2 Broom Stick\n" + "1 2 Billiard Cue\n" + "19 2 Rat Poison\n" + "6 2 Trowel\n"
        + "2 4 Big Red Hammer\n" + "6 2 Pinking Shears\n" + "18 3 Duck Decoy\n" + "13 2 Bad Cream\n"
        + "18 2 Monkey Hand\n" + "11 2 Tight Hat\n" + "19 2 Piece of Rope\n" + "9 3 Silken Cord\n"
        + "7 2 Loud Noise";

    this.duplicateItemWorld = "36 30 Doctor Lucky's Mansion\n" + "50 Doctor Lucky\n"
        + "Fortune the cat\n" + "1\n" + "22 19 23 26 Armory\n" + "2\n" + "0 3 Crepe Pan\n"
        + "0 2 Crepe Pan\n";

    this.overlappingSpaces = "36 30 Doctor Lucky's Mansion\n" + "50 Doctor Lucky\n"
        + "Fortune the cat\n" + "2\n" + "22 19 23 26 Armory\n" + "22 19 23 29 Overlap\n" + "1\n"
        + "0 3 Crepe Pan\n";

    this.outOfBoundsSpace = "36 30 Doctor Lucky's Mansion\n" + "50 Doctor Lucky\n"
        + "Fortune the cat\n" + "2\n" + "22 19 23 26 Armory\n" + "-5 19 23 29 Overlap\n" + "1\n"
        + "0 3 Crepe Pan\n";

    this.duplicateNameSpace = "36 30 Doctor Lucky's Mansion\n" + "50 Doctor Lucky\n"
        + "Fortune the cat\n" + "2\n" + "22 19 23 26 Armory\n" + "1 1 2 2 Armory\n" + "1\n"
        + "0 3 Crepe Pan\n";

    this.noNeighborSpace = "36 30 Doctor Lucky's Mansion\n" + "50 Doctor Lucky\n"
        + "Fortune the cat\n" + "22\n" + "0 1 0 1 Lonely\n" + "22 19 23 26 Armory\n"
        + "16 21 21 28 Billiard Room\n" + "28  0 35  5 Carriage House\n"
        + "12 11 21 20 Dining Hall\n" + "22 13 25 18 Drawing Room\n" + "26 13 27 18 Foyer\n"
        + "28 26 35 29 Green House\n" + "30 20 35 25 Hedge Maze\n" + "16  3 21 10 Kitchen\n"
        + " 0  3  5  8 Lancaster Room\n" + " 4 23  9 28 Library\n" + " 2  9  7 14 Lilac Room\n"
        + " 2 15  7 22 Master Suite\n" + " 0 23  3 28 Nursery\n" + "10  5 15 10 Parlor\n"
        + "28 12 35 19 Piazza\n" + " 6  3  9  8 Servants' Quarters\n"
        + " 8 11 11 20 Tennessee Room\n" + "10 21 15 26 Trophy Room\n" + "22  5 23 12 Wine Cellar\n"
        + "30  6 35 11 Winter Garden\n" + "20\n" + "8 3 Crepe Pan\n" + "4 2 Letter Opener\n"
        + "12 2 Shoe Horn\n" + "8 3 Sharp Knife\n" + "0 3 Revolver\n" + "15 3 Civil War Cannon\n"
        + "2 4 Chain Saw\n" + "16 2 Broom Stick\n" + "1 2 Billiard Cue\n" + "19 2 Rat Poison\n"
        + "6 2 Trowel\n" + "2 4 Big Red Hammer\n" + "6 2 Pinking Shears\n" + "18 3 Duck Decoy\n"
        + "13 2 Bad Cream\n" + "18 2 Monkey Hand\n" + "11 2 Tight Hat\n" + "19 2 Piece of Rope\n"
        + "9 3 Silken Cord\n" + "7 2 Loud Noise";

    this.weakCharacter = "36 30 Doctor Lucky's Mansion\n" + "3 Doctor Lucky\n" + "Fortune the cat\n"
        + "21\n" + "22 19 23 26 Armory\n" + "16 21 21 28 Billiard Room\n"
        + "28  0 35  5 Carriage House\n" + "12 11 21 20 Dining Hall\n"
        + "22 13 25 18 Drawing Room\n" + "26 13 27 18 Foyer\n" + "28 26 35 29 Green House\n"
        + "30 20 35 25 Hedge Maze\n" + "16  3 21 10 Kitchen\n" + " 0  3  5  8 Lancaster Room\n"
        + " 4 23  9 28 Library\n" + " 2  9  7 14 Lilac Room\n" + " 2 15  7 22 Master Suite\n"
        + " 0 23  3 28 Nursery\n" + "10  5 15 10 Parlor\n" + "28 12 35 19 Piazza\n"
        + " 6  3  9  8 Servants' Quarters\n" + " 8 11 11 20 Tennessee Room\n"
        + "10 21 15 26 Trophy Room\n" + "22  5 23 12 Wine Cellar\n" + "30  6 35 11 Winter Garden\n"
        + "20\n" + "8 3 Crepe Pan\n" + "4 2 Letter Opener\n" + "12 2 Shoe Horn\n"
        + "8 3 Sharp Knife\n" + "0 3 Revolver\n" + "15 3 Civil War Cannon\n" + "2 10 Chain Saw\n"
        + "16 2 Broom Stick\n" + "1 2 Billiard Cue\n" + "19 2 Rat Poison\n" + "6 2 Trowel\n"
        + "2 4 Big Red Hammer\n" + "6 2 Pinking Shears\n" + "18 3 Duck Decoy\n" + "13 2 Bad Cream\n"
        + "18 2 Monkey Hand\n" + "11 2 Tight Hat\n" + "19 2 Piece of Rope\n" + "9 3 Silken Cord\n"
        + "7 2 Loud Noise";
  }

  /**
   * Test creating world from readable.
   */
  @Test
  public void testWorldCreation() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);

    assertEquals("Doctor Lucky's Mansion", world.toString());
  }

  /**
   * Test getting rows and columns.
   */
  @Test
  public void testGetRowsAndColumns() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);

    assertEquals(36, world.getRows());
    assertEquals(30, world.getColumns());

  }

  /**
   * Test adding an out of bounds space.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testAddOutOfBoundsSpace() {
    Readable worldReadable = new StringReader(this.outOfBoundsSpace);

    new World(worldReadable, 1);
  }

  /**
   * Test adding an overlapping space.
   */
  @Test(expected = IllegalStateException.class)
  public void testAddOverlappingSpace() {
    Readable worldReadable = new StringReader(this.overlappingSpaces);

    new World(worldReadable, 1);
  }

  /**
   * Test adding a space with a duplicate name.
   */
  @Test(expected = IllegalStateException.class)
  public void testAddDuplicatedNameSpace() {
    Readable worldReadable = new StringReader(this.duplicateNameSpace);

    new World(worldReadable, 1);
  }

  /**
   * Test adding an item with a duplicate name.
   */
  @Test(expected = IllegalStateException.class)
  public void testAddDuplicatedNameItem() {
    Readable worldReadable = new StringReader(this.duplicateItemWorld);

    new World(worldReadable, 1);
  }

  /**
   * Test getting the spaces in the world.
   */
  @Test
  public void testGetSpaces() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    List<String> spaces = world.getSpaces();

    assertEquals(21, spaces.size());

    assertEquals("Foyer", spaces.get(5));

  }

  /**
   * Test getting target character.
   */
  @Test
  public void testGetTargetCharacter() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);

    assertEquals("Doctor Lucky", world.getTargetCharacter());
    assertEquals("Armory", world.getTargetCharacterSpace());
  }

  /**
   * Test pet starts in same space as target character.
   */
  @Test
  public void testGetTargetPetStartingSpace() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);

    assertTrue(world.spaceDescription(world.getSpaces().get(0))
        .contains("Target character, Doctor Lucky, is in the space!"));
    assertTrue(world.spaceDescription(world.getSpaces().get(0))
        .contains("Target pet, Fortune the cat, is in the space!"));
  }

  /**
   * Test to make sure viewNeighbors is working for no neighbors.
   */
  @Test
  public void testNoNeighbors() {
    Readable worldReadable = new StringReader(this.noNeighborSpace);
    World world = new World(worldReadable, 1);

    List<String> neighbors = world.viewNeighbors("Lonely");

    assertEquals(0, neighbors.size());
  }

  /**
   * Test to make sure viewNeighbors is working for one neighbors.
   */
  @Test
  public void testOneNeighbors() {
    Readable worldReadable = new StringReader(this.worldString);
    World world = new World(worldReadable, 1);

    String spaceName = world.getSpaces().get(2);
    List<String> neighbors = world.viewNeighbors(spaceName);

    assertEquals(1, neighbors.size());
  }

  /**
   * Test to make sure viewNeighbors is working for multiple neighbors.
   */
  @Test
  public void testMultipleNeighbors() {
    Readable worldReadable = new StringReader(this.worldString);
    World world = new World(worldReadable, 1);

    String spaceName = world.getSpaces().get(0);
    List<String> neighbors = world.viewNeighbors(spaceName);

    assertEquals(3, neighbors.size());
  }

  /**
   * Test space description with no neighbors.
   */
  @Test
  public void testSpaceDescriptionNoNeighbor() {
    Readable worldReadable = new StringReader(this.noNeighborSpace);

    WorldInterface world = new World(worldReadable, 1);

    StringBuilder expected = new StringBuilder();
    expected.append("Lonely:\n");
    expected.append("has no neighbors\n");
    expected.append("has 1 item: Revolver\n");
    expected.append("has no protagonist characters\n");
    expected.append("Target character, Doctor Lucky, is in the space!\n");
    expected.append("Target pet, Fortune the cat, is in the space!");

    String spaceDesc = world.spaceDescription("Lonely");

    assertEquals(expected.toString(), spaceDesc);
  }

  /**
   * Test space description with one neighbors.
   */
  @Test
  public void testSpaceDescriptionOneNeighbor() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    String spaceName = world.getSpaces().get(2);

    StringBuilder expected = new StringBuilder();
    expected.append("Carriage House:\n");
    expected.append("has 1 neighbor: Winter Garden\n");
    expected.append("has 2 items: Chain Saw, Big Red Hammer\n");
    expected.append("has no protagonist characters");

    String spaceDesc = world.spaceDescription(spaceName);

    assertEquals(expected.toString(), spaceDesc);
  }

  /**
   * Test space description with multiple neighbors.
   */
  @Test
  public void testSpaceDescriptionMultipleNeighbors() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    String spaceName = world.getSpaces().get(0);

    StringBuilder expected = new StringBuilder();
    expected.append("Armory:\n");
    expected.append("has 3 neighbors: Billiard Room, Dining Hall, Drawing Room\n");
    expected.append("has 1 item: Revolver\n");
    expected.append("has no protagonist characters\n");
    expected.append("Target character, Doctor Lucky, is in the space!\n");
    expected.append("Target pet, Fortune the cat, is in the space!");

    String spaceDesc = world.spaceDescription(spaceName);

    assertEquals(expected.toString(), spaceDesc);
  }

  /**
   * Test space description with target pet.
   */
  @Test
  public void testSpaceDescriptionWithTargetPet() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    String spaceName = world.getSpaces().get(0);

    String spaceDesc = world.spaceDescription(spaceName);

    assertTrue(spaceDesc.contains("Target pet, Fortune the cat, is in the space!"));
  }

  /**
   * Test space description without target pet.
   */
  @Test
  public void testSpaceDescriptionWithoutTargetPet() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    String spaceName = world.getSpaces().get(1);

    String spaceDesc = world.spaceDescription(spaceName);

    assertTrue(!spaceDesc.contains("Target pet, Fortune the cat, is in the space!"));
  }

  /**
   * Test space description neighbor with pet.
   */
  @Test
  public void testSpaceDescriptionNeighborWithTargetPet() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    String spaceName = world.getSpaces().get(1);

    String spaceDesc = world.spaceDescription(spaceName);

    // Billiard room, would usually have 3 neighbors
    assertTrue(spaceDesc.contains("Billiard Room:"));
    assertTrue(spaceDesc.contains("has 2 neighbors"));
  }

  /**
   * Test space description neighbors without pet.
   */
  @Test
  public void testSpaceDescriptionNeighborWithoutTargetPet() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    String spaceName = world.getSpaces().get(20);

    String spaceDesc = world.spaceDescription(spaceName);
    // Winter Garden would usually have 2 neighbors
    assertTrue(spaceDesc.contains("Winter Garden:"));
    assertTrue(spaceDesc.contains("has 2 neighbors"));
  }

  /**
   * Testing getTurn while there are no players in the game.
   */
  @Test
  public void getTurnNoPlayers() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    assertNull(world.getTurn());
  }

  /**
   * Test getTurn with players in game. This also tests to make sure it gets the
   * right player as turns are completed.
   */
  @Test
  public void getTurnWithPlayers() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    world.addCharacter(ProtagonistCharacterTypes.COMPUTER, "comp", 1, "kitchen");
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "test", 1, "kitchen");
    assertNotNull(world.getTurn());
    assertEquals("comp", world.getTurn());
    world.doComputerTurn();
    assertEquals("test", world.getTurn());
    world.moveProtagonistCharacter("parlor");
    assertEquals("comp", world.getTurn());
  }

  /**
   * Test getting character space with the name of a character that is not in the
   * game.
   */
  @Test(expected = IllegalArgumentException.class)
  public void getCharacterSpaceWithMissingName() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    world.getProtagonistSpace("DNE");
  }

  /**
   * Test getting character that is in the game.
   */
  @Test
  public void getCharacterSpaceWithCorrectName() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "player", 1, "kitchen");
    assertEquals("Kitchen", world.getProtagonistSpace("player"));
    world.moveProtagonistCharacter("parlor");
    assertEquals("Parlor", world.getProtagonistSpace("player"));
  }

  /**
   * Test moving protagonist character to a non-neighboring space.
   */
  @Test(expected = IllegalArgumentException.class)
  public void moveProtagonistToBadSpace() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "player", 1, "kitchen");
    assertEquals("Kitchen", world.getProtagonistSpace("player"));
    world.moveProtagonistCharacter("Green House");
  }

  /**
   * Test moving protagonist character to a space that doesn't exist.
   */
  @Test(expected = IllegalArgumentException.class)
  public void moveProtagonistToMissingSpace() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "player", 1, "kitchen");
    assertEquals("Kitchen", world.getProtagonistSpace("player"));
    world.moveProtagonistCharacter("DNE");
  }

  /**
   * Test moving protagonist character to a new space.
   */
  @Test
  public void moveProtagonist() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "player", 1, "kitchen");
    assertEquals("Kitchen", world.getProtagonistSpace("player"));
    world.moveProtagonistCharacter("Parlor");
    assertEquals("Parlor", world.getProtagonistSpace("player"));

    // Target character should have moved
    assertEquals("Billiard Room", world.getTargetCharacterSpace());
    assertTrue(world.spaceDescription("Billiard Room")
        .contains("Target pet, Fortune the cat, is in the space!"));
  }

  /**
   * Adding character to non-existing space.
   */
  @Test(expected = IllegalArgumentException.class)
  public void addCharacterToNonExistentSpace() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "player", 1, "DNE");
  }

  /**
   * Adding character to null space.
   */
  @Test(expected = IllegalArgumentException.class)
  public void addCharacterToNullSpace() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "player", 1, null);
  }

  /**
   * Adding character with null name.
   */
  @Test(expected = IllegalArgumentException.class)
  public void addCharacterNullName() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, null, 1, "kitchen");
  }

  /**
   * Adding character with blank name.
   */
  @Test(expected = IllegalArgumentException.class)
  public void addCharacterBlankName() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "", 1, "kitchen");
  }

  /**
   * Adding character with duplicate name.
   */
  @Test(expected = IllegalStateException.class)
  public void addCharacterDuplicateName() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "test", 1, "kitchen");
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "test", 1, "kitchen");
  }

  /**
   * Adding character with null type.
   */
  @Test(expected = IllegalArgumentException.class)
  public void addCharacterNullType() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    world.addCharacter(null, "test", 1, "kitchen");
  }

  /**
   * Adding character with < 1 maxItems.
   */
  @Test(expected = IllegalArgumentException.class)
  public void addCharacterMaxItemTooLow() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "test", 0, "kitchen");
  }

  /**
   * Adding character.
   */
  @Test
  public void addCharacter() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar", 1, "kitchen");
    world.addCharacter(ProtagonistCharacterTypes.COMPUTER, "comp", 3, "parlor");

    // First player added's turn
    assertEquals("testChar", world.getTurn());

    // Players in correct space
    assertEquals("Kitchen", world.getProtagonistSpace("testChar"));
    assertEquals("Parlor", world.getProtagonistSpace("comp"));

    // Spaces contain the characters
    assertTrue(world.spaceDescription("Kitchen").contains("testChar"));
    assertTrue(world.spaceDescription("Parlor").contains("comp"));

  }

  /**
   * Get 0 Protagonists.
   */
  @Test
  public void testGetNoProtagonists() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    assertEquals(0, world.getProtagonists().size());
  }

  /**
   * Get 1 Protagonist.
   */
  @Test
  public void testGeOneProtagonist() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar", 1, "kitchen");

    assertEquals(1, world.getProtagonists().size());
  }

  /**
   * Get multiple Protagonists.
   */
  @Test
  public void testGetMultipleProtagonists() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar1", 1, "kitchen");
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar2", 1, "kitchen");
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar3", 1, "kitchen");
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar4", 1, "kitchen");

    assertEquals(4, world.getProtagonists().size());
  }

  /**
   * Test isGameOver.
   */
  @Test
  public void testGameOver() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 1);
    assertFalse(world.isGameOver());

    world.addCharacter(ProtagonistCharacterTypes.COMPUTER, "testChar1", 1, "kitchen");
    world.doComputerTurn();
    assertTrue(world.isGameOver());

  }

  /**
   * Test doComputerTurn.
   */
  @Test
  public void testComputerTurn() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);

    world.addCharacter(ProtagonistCharacterTypes.COMPUTER, "testChar1", 1, "kitchen");
    world.doComputerTurn();

    // Not in the same room as the target character
    // There are 2 items in the kitchen, the character should have picked up the
    // Crepe Pan
    assertTrue(world.describeCharacter("testChar1").contains("Crepe Pan"));

    world.doComputerTurn();

    // Not in the same room as the target character
    // The character's inventory is full so cannot pick up item
    // Character should move
    assertTrue(world.describeCharacter("testChar1").contains("Dining Hall"));

    world.doComputerTurn();

    // Not in the same room as the target character
    // The character's inventory is full so cannot pick up item
    // Character should move
    world.describeCharacter("testChar1");
    assertTrue(world.describeCharacter("testChar1").contains("Armory")
        && world.describeCharacter("testChar1").contains("Crepe Pan"));

    // Make sure the target character and pet has moved 3 times
    assertEquals("Dining Hall", world.getTargetCharacterSpace());
    assertTrue(world.spaceDescription("Drawing Room")
        .contains("Target pet, Fortune the cat, is in the space!"));

  }

  /**
   * Test doComputerTurn when in same space as target character.
   */
  @Test
  public void testComputerTurnAttack() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);

    world.addCharacter(ProtagonistCharacterTypes.COMPUTER, "testChar1", 1, "armory");
    world.doComputerTurn();

    assertEquals(49, world.getTargetCharacterHealth());

    // Not in the same room as the target character anymore
    // There are 2 items in the kitchen, the character should have picked up the
    // Crepe Pan
    world.doComputerTurn();
    assertTrue(world.describeCharacter("testChar1").contains("Revolver"));
  }

  /**
   * Test doComputerTurn when in same space as target character with 1 item.
   */
  @Test
  public void testComputerTurnAttackOneItem() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);

    world.addCharacter(ProtagonistCharacterTypes.COMPUTER, "testChar1", 1, "billiard room");
    // Will pick up billiard cue
    world.doComputerTurn();
    assertTrue(world.describeCharacter("testChar1").contains("Billiard Cue"));

    // Target character will now be in the same room, computer should attack with
    // billiard cue
    world.doComputerTurn();
    assertEquals(48, world.getTargetCharacterHealth());
  }

  /**
   * Test doComputerTurn when in same space as target character with multiple
   * items.
   */
  @Test
  public void testComputerTurnAttackMultipleItems() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);

    world.addCharacter(ProtagonistCharacterTypes.COMPUTER, "testChar1", 3, "Carriage House");

    // Will pick up Chain Saw
    world.doComputerTurn();
    assertTrue(world.describeCharacter("testChar1").contains("Chain Saw"));

    // Will pick up Big Red Hammer
    world.doComputerTurn();
    assertTrue(world.describeCharacter("testChar1").contains("Big Red Hammer"));

    // Target character will now be in the same room, computer should attack with
    // chain saw since it does the most damage
    world.doComputerTurn();
    assertEquals(40, world.getTargetCharacterHealth());
  }

  /**
   * Attack not in the same space as target character.
   */
  @Test(expected = IllegalStateException.class)
  public void testInvalidAttack() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar1", 3, "Carriage House");

    world.attack(null);
  }

  /**
   * Test attack seen by another character.
   */
  public void testSeenAttack() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "attacker", 3, "Armory");
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar1", 3, "Drawing Room");

    // Attack fails and target character takes no damage
    assertFalse(world.attack(null));
    assertEquals(50, world.getTargetCharacterHealth());
  }

  /**
   * Test attack not seen by another character.
   */
  public void testUnseenAttack() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "attacker", 3, "Armory");

    // Target character takes damage
    assertFalse(world.attack(null));
    assertEquals(49, world.getTargetCharacterHealth());
  }

  /**
   * Test attack seen by another character with item.
   */
  public void testSeenAttackWithItem() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "attacker", 3, "Carriage House");
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar1", 3, "Drawing Room");
    world.grabItem("Big Red Hammer");

    // Other character looks around
    world.lookAround();

    // Attack fails and target character takes no damage
    assertFalse(world.attack("Big Red Hammer"));
    assertEquals(50, world.getTargetCharacterHealth());

    // Item should be removed from the game
    assertFalse(world.describeCharacter("attacker").contains("Big Red Hammer"));
  }

  /**
   * Test attack not seen by another character with item.
   */
  public void testUnseenAttackWithItem() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "attacker", 3, "Billiard Room");
    world.grabItem("Billiard Cue");

    // Target character takes damage
    assertFalse(world.attack("Billiard Cue"));
    assertEquals(46, world.getTargetCharacterHealth());

    // Item should be removed from the game
    assertFalse(world.describeCharacter("attacker").contains("Billiard Cue"));
  }

  /**
   * Test attack wins the game.
   */
  public void testAttackWins() {
    Readable worldReadable = new StringReader(this.weakCharacter);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "attacker", 3, "Billiard Room");
    world.grabItem("Billiard Cue");

    assertEquals(null, world.getWinner());

    // Target character takes damage
    assertFalse(world.attack("Billiard Cue"));
    assertEquals(-1, world.getTargetCharacterHealth());

    // winner
    assertTrue(world.isGameOver());
    assertEquals("attacker", world.getWinner());
  }

  /**
   * Test attack doesn't wins the game.
   */
  public void testAttackDoesNotWin() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "attacker", 3, "Billiard Room");
    world.grabItem("Billiard Cue");

    assertEquals(null, world.getWinner());

    // Target character takes damage
    assertFalse(world.attack("Billiard Cue"));
    assertEquals(46, world.getTargetCharacterHealth());

    // No winner
    assertFalse(world.isGameOver());
    assertEquals(null, world.getWinner());
  }

  /**
   * Test grabbing an item that doesn't exist in the world.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testGrabNonExistentItem() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);

    world.grabItem("DNE");
  }

  /**
   * Test grabbing an item that's not in current player's space.
   */
  @Test(expected = IllegalStateException.class)
  public void testGrabItemNoCharacters() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);

    world.grabItem("Revolver");
  }

  /**
   * Test grabbing an item that's not in current player's space.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testGrabBadItem() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);

    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar1", 1, "kitchen");

    world.grabItem("Revolver");
  }

  /**
   * Test grabbing an item in the world.
   */
  @Test
  public void testGrabItem() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar1", 1, "kitchen");

    world.grabItem("Crepe Pan");
  }

  /**
   * Test looking around when it's no on'e turn.
   */
  @Test(expected = IllegalStateException.class)
  public void testBadLookAround() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);

    world.lookAround();
  }

  /**
   * Test looking around.
   */
  @Test
  public void testLookAround() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar1", 1, "kitchen");

    StringBuilder expected = new StringBuilder();
    expected.append("From Kitchen there are 3 neighbors.\n");
    expected.append("Dining Hall:\n");
    expected.append("has 7 neighbors: Billiard Room, Drawing Room, Kitchen, Parlor, ");
    expected.append("Tennessee Room, Trophy Room, Wine Cellar\n");
    expected.append("has no items\n");
    expected.append("has no protagonist characters\n");
    expected.append("Parlor:\n");
    expected.append("has 4 neighbors: Dining Hall, Kitchen, Servants' Quarters, Tennessee Room\n");
    expected.append("has no items\n");
    expected.append("has no protagonist characters\n");
    expected.append("Wine Cellar:\n");
    expected.append("has 3 neighbors: Dining Hall, Drawing Room, Kitchen\n");
    expected.append("has 2 items: Rat Poison, Piece of Rope\n");
    expected.append("has no protagonist characters\n");

    String spaceDescription = world.lookAround();

    assertEquals(expected.toString(), spaceDescription);
  }

  /**
   * Test looking around with pet in a neighbor.
   */
  @Test
  public void testLookAroundWithCatInNeighbor() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar1", 1, "kitchen");

    // Usually the dining hall would have 8 neighbors, but the pet hides the armory
    StringBuilder expected = new StringBuilder();
    expected.append("From Kitchen there are 3 neighbors.\n");
    expected.append("Dining Hall:\n");
    expected.append("has 7 neighbors: Billiard Room, Drawing Room, Kitchen, Parlor, ");

    String spaceDescription = world.lookAround();

    assertTrue(spaceDescription.contains(expected.toString()));
  }

  /**
   * Test looking around without a pet in neighbor.
   */
  @Test
  public void testLookAroundWithoutCatInNeighbor() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar1", 1, "Armory");

    StringBuilder expected = new StringBuilder();
    expected.append("From Armory there are 3 neighbors.\n");

    String spaceDescription = world.lookAround();

    assertTrue(spaceDescription.contains(expected.toString()));
  }

  /**
   * Test get protagonist space of character not in game.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testBadGetProtagonistSpace() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);

    world.getProtagonistSpace("DNE");
  }

  /**
   * Test get protagonist space.
   */
  @Test
  public void testGetProtagonistSpace() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "test", 1, "kitchen");

    assertEquals("Kitchen", world.getProtagonistSpace("test"));
  }

  /**
   * Test get isComputer for character not in game.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testBadIsComputer() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);

    world.isComputer("DNE");
  }

  /**
   * Test get protagonist space.
   */
  @Test
  public void testIsComputer() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "test", 1, "kitchen");
    world.addCharacter(ProtagonistCharacterTypes.COMPUTER, "comp", 1, "kitchen");

    assertFalse(world.isComputer("test"));
    assertTrue(world.isComputer("comp"));
  }

  /**
   * Test describe character for character not in game.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testBadDescribeCharacter() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);

    world.describeCharacter("DNE");
  }

  /**
   * Test describe character.
   */
  @Test
  public void testDescribeCharacter() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "test", 2, "kitchen");

    assertEquals("test is in Kitchen holding 0 item(s)", world.describeCharacter("test"));

    world.grabItem("Crepe Pan");

    assertEquals("test is in Kitchen holding 1 item(s): [Crepe Pan]",
        world.describeCharacter("test"));

    world.grabItem("Sharp Knife");

    assertEquals("test is in Kitchen holding 2 item(s): [Crepe Pan, Sharp Knife]",
        world.describeCharacter("test"));

  }

  /**
   * Test generate pet's path.
   */
  @Test
  public void testPetsPath() {
    Readable worldReadable = new StringReader(this.worldString);

    List<String> expected = new ArrayList<String>();
    expected.add("Armory");
    expected.add("Billiard Room");
    expected.add("Dining Hall");
    expected.add("Drawing Room");
    expected.add("Foyer");
    expected.add("Piazza");
    expected.add("Hedge Maze");
    expected.add("Green House");
    expected.add("Winter Garden");
    expected.add("Carriage House");
    expected.add("Wine Cellar");
    expected.add("Kitchen");
    expected.add("Parlor");
    expected.add("Servants' Quarters");
    expected.add("Lancaster Room");
    expected.add("Lilac Room");
    expected.add("Master Suite");
    expected.add("Library");
    expected.add("Nursery");
    expected.add("Trophy Room");
    expected.add("Tennessee Room");

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "test", 2, "kitchen");

    assertTrue(world.spaceDescription(expected.get(0))
        .contains("Target pet, Fortune the cat, is in the space!"));

    for (int i = 1; i < world.getSpaces().size(); i++) {
      world.lookAround();
      // Target pet should now be in next space
      assertTrue(world.spaceDescription(expected.get(i))
          .contains("Target pet, Fortune the cat, is in the space!"));
    }

    // Loop around to first space
    world.lookAround();
    assertTrue(world.spaceDescription(expected.get(0))
        .contains("Target pet, Fortune the cat, is in the space!"));
  }

  /**
   * Test move pet.
   */
  @Test
  public void testMovePet() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar", 3, "Armory");
    world.movePet("Kitchen");

    // Pet was moved to Kitchen then moved after turn ended to dining hall
    // which is the first DFS position in the pet's new path
    assertTrue(world.spaceDescription("Dining Hall")
        .contains("Target pet, Fortune the cat, is in the space!"));
  }

  /**
   * Test move pet to non-existent space.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testInvalidMovePet() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar", 3, "Armory");
    world.movePet("DNE");
  }

  /**
   * Test move pet to null space.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testNullMovePet() {
    Readable worldReadable = new StringReader(this.worldString);

    WorldInterface world = new World(worldReadable, 5);
    world.addCharacter(ProtagonistCharacterTypes.PLAYER, "testChar", 3, "Armory");
    world.movePet(null);
  }

  /**
   * Testing equals method.
   */
  @Test
  public void testEquals() {
    Readable worldReadable = new StringReader(this.worldString);
    Readable worldReadable2 = new StringReader(this.worldString2);
    Readable worldReadable3 = new StringReader(this.worldString3);

    WorldInterface world = new World(worldReadable, 1);
    WorldInterface world2 = new World(worldReadable2, 1);
    WorldInterface world3 = new World(worldReadable3, 1);

    assertTrue(world.equals(world));
    assertFalse(world.equals(world2));
    assertTrue(world.equals(world3));
  }

}
