package world;

import character.AntagonistCharacter;
import character.Pet;
import character.Protagonist;
import character.ProtagonistCharacter;
import character.ProtagonistCharacterTypes;
import character.TargetCharacter;
import character.TargetPet;
import item.Item;
import item.SpaceItem;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import java.util.stream.Collectors;
import space.Space;
import space.WorldSpace;

/**
 * A World represented by a name, number of rows, and number of columns.
 *
 */
public class World implements WorldInterface {

  private final String name;
  private final int rows;
  private final int columns;
  private List<Space> spaces;
  private List<Item> worldItems;
  private AntagonistCharacter targetCharacter;
  private Pet targetPet;
  private List<ProtagonistCharacter> protagonists;
  private ProtagonistCharacter currentTurn;
  private int turnsRemaining;
  private ProtagonistCharacter winner;

  /**
   * Generate a world from a readable.
   *
   * @param worldDescription The description of everything in the world
   * @param maxTurns         The max number of turns in the game
   */
  public World(Readable worldDescription, int maxTurns)
      throws IllegalArgumentException, IllegalStateException {

    if (worldDescription == null) {
      throw new IllegalArgumentException("Cannot create world from null input!");
    }

    if (maxTurns < 1) {
      throw new IllegalArgumentException("There must be at least one turn!");
    }

    this.turnsRemaining = maxTurns;
    this.winner = null;

    Scanner worldScanner = new Scanner(worldDescription);
    String currentLine;
    String[] text;

    // World Description Line
    currentLine = worldScanner.nextLine().trim();
    // Split into 3 items
    text = currentLine.split("\\s+", 3);
    this.rows = Integer.parseInt(text[0]);
    this.columns = Integer.parseInt(text[1]);
    this.name = text[2];

    // Target Character Line
    currentLine = worldScanner.nextLine().trim();
    // Split into 2 items
    text = currentLine.split("\\s+", 2);
    this.targetCharacter = new TargetCharacter(text[1], Integer.parseInt(text[0]));

    // Target Pet Line
    currentLine = worldScanner.nextLine().trim();
    this.targetPet = new TargetPet(currentLine);

    // Get the number of spaces
    currentLine = worldScanner.nextLine().trim();
    int numberSpaces = Integer.parseInt(currentLine);

    this.spaces = new ArrayList<Space>();
    this.worldItems = new ArrayList<Item>();

    // Add all the spaces to the world
    WorldSpace newSpace;
    for (int i = 0; i < numberSpaces; i++) {
      currentLine = worldScanner.nextLine().trim();
      // Split into 5 items
      text = currentLine.split("\\s+", 5);

      newSpace = new WorldSpace(text[4], Integer.parseInt(text[0]), Integer.parseInt(text[2]),
          Integer.parseInt(text[1]), Integer.parseInt(text[3]));

      this.addSpace(newSpace);
    }

    // Get the number of items
    currentLine = worldScanner.nextLine();
    SpaceItem newItem;
    int numberItems = Integer.parseInt(currentLine);

    // Add all the items to their correct spaces
    for (int i = 0; i < numberItems; i++) {
      currentLine = worldScanner.nextLine().trim();
      // Split into 3 items
      text = currentLine.split("\\s+", 3);

      newItem = new SpaceItem(text[2], Integer.parseInt(text[1]));
      for (Item currentItems : this.worldItems) {
        if (currentItems.getName().equals(newItem.getName())) {
          worldScanner.close();
          throw new IllegalStateException("No two items in the world can share a name!");
        }
      }

      this.worldItems.add(newItem);
      this.spaces.get(Integer.parseInt(text[0])).addItem(newItem);
    }

    // Close the scanner
    worldScanner.close();

    // Initialize other instance variable
    this.protagonists = new ArrayList<ProtagonistCharacter>();

    // Set the target character's path and first space
    this.targetCharacter.setPath(this.spaces);

    // Get the target character's space so we can place the target pet
    String targetSpaceName = this.targetCharacter.getCurrentSpace();
    Space targetSpace = this.getSpaceByName(targetSpaceName);

    this.targetPet.move(targetSpace);
    List<Space> petsPath = this.generatePetsPath(this.spaces.get(0));

    this.targetPet.setPath(petsPath);
  }

  @Override
  public BufferedImage drawWorld() {
    final int Scale = 100;
    BufferedImage worldImage = new BufferedImage(Scale * this.columns + 2 * Scale,
        Scale * this.rows + 2 * Scale, BufferedImage.TYPE_INT_RGB);

    Graphics2D worldGraphics = (Graphics2D) worldImage.createGraphics();
    worldGraphics.setColor(Color.WHITE);
    worldGraphics.fillRect(0, 0, this.columns * Scale + 2 * Scale, this.rows * Scale + 2 * Scale);
    worldGraphics.setColor(Color.BLACK);
    worldGraphics.setStroke(new BasicStroke(1));

    int rectTopLeftCornerColToScale;
    int rectTopLeftCornerRowToScale;
    int rectWidth;
    int rectHeight;

    for (Space space : this.spaces) {
      rectTopLeftCornerColToScale = space.getUpperLeftCorner().x * Scale + (Scale / 10);
      rectTopLeftCornerRowToScale = space.getUpperLeftCorner().y * Scale + (Scale / 10);
      rectWidth = (space.getLowerRightCorner().x * Scale - space.getUpperLeftCorner().x * Scale)
          + Scale;
      rectHeight = (space.getLowerRightCorner().y * Scale - space.getUpperLeftCorner().y * Scale)
          + Scale;

      worldGraphics.drawRect(rectTopLeftCornerColToScale, rectTopLeftCornerRowToScale, rectWidth,
          rectHeight);

      worldGraphics.setFont(new Font("TimesRoman", Font.PLAIN, Scale / 2));
      worldGraphics.drawString(space.getName(), rectTopLeftCornerColToScale,
          rectTopLeftCornerRowToScale + (Scale / 2));
    }

    return worldImage;
  }

  @Override
  public int getRows() {
    return this.rows;
  }

  @Override
  public int getColumns() {
    return this.columns;
  }

  @Override
  public List<String> getSpaces() {
    List<String> spaceNames = new ArrayList<String>();
    for (Space space : this.spaces) {
      spaceNames.add(space.getName());
    }
    return spaceNames;
  }

  @Override
  public List<String> viewNeighbors(String spaceName) {
    Space space = this.getSpaceByName(spaceName);

    // Remove pet's space from neighbors if it is in one of the neighboring spaces
    List<String> neighbors = space.viewNeighbors();
    neighbors.remove(this.targetPet.getCurrentSpace());
    return neighbors;
  }

  @Override
  public String getTurn() {
    return this.currentTurn != null ? this.currentTurn.getName() : null;
  }

  @Override
  public boolean isComputer(String name) throws IllegalArgumentException {
    ProtagonistCharacter character = this.getCharacterByName(name);
    return character.getCharacterType() == ProtagonistCharacterTypes.COMPUTER ? true : false;
  }

  @Override
  public String getTargetCharacter() {
    return this.targetCharacter.toString();
  }

  @Override
  public String getTargetCharacterSpace() {
    return this.targetCharacter.getCurrentSpace();
  }

  @Override
  public String getProtagonistSpace(String name) throws IllegalArgumentException {
    ProtagonistCharacter character = this.getCharacterByName(name);
    return character.getCurrentSpace();
  }

  @Override
  public void moveProtagonistCharacter(String newSpace) throws IllegalArgumentException {
    Space space = this.getSpaceByName(newSpace);

    this.currentTurn.move(space);
    this.completeTurn();
  }

  @Override
  public String spaceDescription(String spaceName) throws IllegalArgumentException {
    Space space = this.getSpaceByName(spaceName);
    for (Space worldSpace : this.spaces) {
      if (space.equals(worldSpace)) {
        StringBuilder spaceDescription = new StringBuilder();

        spaceDescription.append(String.format("%s:\n", space.getName()));

        List<String> neighbors = space.viewNeighbors();
        neighbors.remove(this.targetPet.getCurrentSpace());
        String neighborsText = this.objectMultiplicityDescription(neighbors, "neighbors");

        spaceDescription.append(neighborsText);
        spaceDescription.append("\n");

        List<String> items = space.viewItems();
        String itemsText = this.objectMultiplicityDescription(items, "items");

        spaceDescription.append(itemsText);
        spaceDescription.append("\n");

        List<String> characters = space.viewProtagonists();
        String charactersText = this.objectMultiplicityDescription(characters,
            "protagonist characters");

        spaceDescription.append(charactersText);

        if (worldSpace.getName().equals(this.targetCharacter.getCurrentSpace())) {
          spaceDescription.append("\n");
          spaceDescription.append(
              String.format("Target character, %s, is in the space!", this.targetCharacter));
        }

        if (worldSpace.getName().equals(this.targetPet.getCurrentSpace())) {
          spaceDescription.append("\n");
          spaceDescription
              .append(String.format("Target pet, %s, is in the space!", this.targetPet));
        }

        return spaceDescription.toString();
      }
    }

    throw new IllegalArgumentException("Space does not exist in the world!");
  }

  @Override
  public void addCharacter(ProtagonistCharacterTypes type, String name, int maxItems,
      String spaceName) throws IllegalArgumentException, IllegalStateException {

    Space space = this.getSpaceByName(spaceName);

    ProtagonistCharacter newCharacter = new Protagonist(name, space, maxItems, type);
    if (this.protagonists.stream()
        .filter(protagonist -> protagonist.getName().equalsIgnoreCase(name))
        .collect(Collectors.toList()).size() > 0) {
      throw new IllegalStateException(String.format("Player name, %s, already taken", name));
    }

    this.protagonists.add(newCharacter);
    space.addProtagonist(newCharacter);

    // If this is the first character in the game, it is their turn
    if (protagonists.size() == 1) {
      this.currentTurn = newCharacter;
    }
  }

  @Override
  public List<String> getProtagonists() {
    return this.protagonists.stream().map(protagonist -> protagonist.getName())
        .collect(Collectors.toList());
  }

  @Override
  public boolean isGameOver() {
    if (this.turnsRemaining <= 0 || this.targetCharacter.getHealth() <= 0) {
      return true;
    }
    return false;
  }

  @Override
  public String doComputerTurn() throws IllegalStateException {
    if (this.currentTurn.getCharacterType() != ProtagonistCharacterTypes.COMPUTER) {
      throw new IllegalStateException("It is not the computer's turn!");
    }
    String computerAction;

    ProtagonistCharacter character = this.currentTurn;
    Space currentSpace = this.getSpaceByName(character.getCurrentSpace());
    List<String> spaceItems = currentSpace.viewItems();
    List<String> neighbors = currentSpace.viewNeighbors();

    // If in the room with the target character and can't be seen, attack
    if (character.getCurrentSpace().equals(this.targetCharacter.getCurrentSpace())
        && !this.canBeSeen(character)) {
      // In same space as target character
      List<String> characterItems = character.viewItems();

      // Figure out the strongest weapon to attack with
      Item strongestWeapon = null;
      Item weapon;
      for (String itemName : characterItems) {
        weapon = this.getItemByName(itemName);
        if (strongestWeapon == null || weapon.getStrength() > strongestWeapon.getStrength()) {
          strongestWeapon = weapon;
        }
      }

      String strongestWeaponName = strongestWeapon != null ? strongestWeapon.getName() : null;

      // Attack with the strongest weapon
      this.attack(strongestWeaponName);
      computerAction = String.format("%s attacked the target character with %s",
          character.getName(), strongestWeaponName == null ? "Eye Poke" : strongestWeaponName);

    } else if (character.viewItems().size() < character.getMaxItems() && spaceItems.size() > 0) {
      // Pick up an item if there is one and the character has space to hold it
      character.grabItem(this.getItemByName(spaceItems.get(0)));
      computerAction = String.format("%s grabbed %s from %s", character.getName(),
          spaceItems.get(0), currentSpace.getName());
    } else if (neighbors.size() > 0) {
      // Move spaces if there is a space to move to
      character.move(this.getSpaceByName(neighbors.get(0)));
      computerAction = String.format("%s moved from %s to %s", character.getName(),
          currentSpace.getName(), neighbors.get(0));
    } else {
      // Look around if there is nothing else to do
      // Computer doesn't really need to do this since it's actions aren't tied to
      // it's knowledge, just return that the character looked around
      computerAction = String.format("%s looked around from %s", character.getName(),
          currentSpace.getName());
    }

    this.completeTurn();
    return computerAction;
  }

  @Override
  public void grabItem(String itemName) throws IllegalArgumentException, IllegalStateException {
    Item item = this.getItemByName(itemName);
    if (this.currentTurn == null) {
      throw new IllegalStateException("It is currently no one's turn!");
    }

    this.currentTurn.grabItem(item);
    this.completeTurn();
  }

  @Override
  public String lookAround() throws IllegalStateException {
    if (this.currentTurn == null) {
      throw new IllegalStateException("It is currently no one's turn!");
    }

    Space space = this.getSpaceByName(this.currentTurn.getCurrentSpace());
    List<String> neighbors = space.viewNeighbors();
    neighbors.remove(this.targetPet.getCurrentSpace());
    StringBuilder neighborInfo = new StringBuilder();
    neighborInfo.append(
        String.format("From %s there are %d neighbors.\n", space.getName(), neighbors.size()));

    for (String neighbor : neighbors) {
      neighborInfo.append(this.spaceDescription(neighbor));
      neighborInfo.append("\n");
    }

    this.completeTurn();
    return neighborInfo.toString();
  }

  @Override
  public String describeCharacter(String characterName) throws IllegalArgumentException {
    ProtagonistCharacter character = this.getCharacterByName(characterName);

    return character.description();
  }

  @Override
  public List<String> getCurrentCharacterItems() throws IllegalStateException {
    if (this.currentTurn == null) {
      throw new IllegalStateException("It is no one's turn!");
    }

    return this.currentTurn.viewItems();
  }

  @Override
  // NOTE: a null weapon represents an eye poke, so it is a valid parameter
  public boolean attack(String weapon) throws IllegalArgumentException, IllegalStateException {
    if (this.currentTurn == null) {
      throw new IllegalStateException("It is no one's turn!");
    }

    if (!this.currentTurn.getCurrentSpace().equals(this.targetCharacter.getCurrentSpace())) {
      throw new IllegalStateException("Player not in same space as target player!");
    }

    // Check if any character can see the attacking player
    boolean seen = this.canBeSeen(this.currentTurn);

    // Get the weapon being used and how much damage it will do
    int damage;
    Item weaponItem;
    if (weapon == null) {
      // Eye poke
      damage = 1;
      weaponItem = null;
    } else {
      List<String> playerWeapons = this.currentTurn.viewItems();

      boolean holding = false;
      for (String playerWeapon : playerWeapons) {
        if (playerWeapon.equalsIgnoreCase(weapon)) {
          holding = true;
          break;
        }
      }
      if (!holding) {
        throw new IllegalArgumentException(
            String.format("%s is not holding %s!", this.currentTurn.getName(), weapon));

      }

      // Get the actual item
      weaponItem = this.getItemByName(weapon);
      damage = weaponItem.getStrength();
    }

    // If using a weapon, remove it from the game
    if (weaponItem != null) {
      this.currentTurn.dropItem(weaponItem);
      this.worldItems.remove(weaponItem);
    }

    if (seen) {
      this.completeTurn();
      return false;
    }

    // If not seen, damage the target character
    this.targetCharacter.takeDamage(damage);
    if (this.targetCharacter.getHealth() <= 0) {
      this.winner = this.currentTurn;
    }

    this.completeTurn();
    return true;
  }

  @Override
  public String getWinner() {
    if (winner == null) {
      return null;
    }
    return this.winner.getName();
  }

  @Override
  public void movePet(String newSpace) throws IllegalArgumentException {
    if (newSpace == null) {
      throw new IllegalArgumentException("Space cannot be null!");
    }

    Space space = this.getSpaceByName(newSpace);
    this.targetPet.move(space);

    // Regenerate pet's path
    this.targetPet.setPath(this.generatePetsPath(space));
    this.completeTurn();
  }

  @Override
  public int getTargetCharacterHealth() throws IllegalStateException {
    if (this.targetCharacter == null) {
      throw new IllegalArgumentException("No target character!");
    }

    return this.targetCharacter.getHealth();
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
    if (!(o instanceof World)) {
      return false;
    }

    // The successful instanceof check means our cast will succeed:
    World that = (World) o;

    // Make sure the name and the dimensions are equal
    return this.name.equals(that.name) && this.rows == that.rows && this.columns == that.columns;
  }

  @Override
  public int hashCode() {
    return Objects.hash(this.name, this.rows, this.columns);
  }

  /**
   * Add a space to the world.
   *
   * @param space The space to add to the world
   * @throws IllegalStateException If the space being added overlaps with an
   *                               existing space in the world
   * @throws IllegalStateException If the space is out of bounds of the world
   */
  private void addSpace(Space space) throws IllegalStateException {
    Point upperLeft;
    Point lowerRight;

    upperLeft = space.getUpperLeftCorner();
    lowerRight = space.getLowerRightCorner();

    if (upperLeft.x < 0 || upperLeft.y < 0 || lowerRight.x > this.columns
        || lowerRight.y > this.rows) {
      throw new IllegalStateException("Space out of bounds of the world!");
    }

    List<Space> neighbors = new ArrayList<Space>();
    for (Space currentSpace : this.spaces) {
      if (this.isOverlapping(space, currentSpace)) {
        throw new IllegalStateException("Space overlaps an existing space!");
      }

      if (space.getName().equals(currentSpace.getName())) {
        throw new IllegalStateException("No two spaces can have the same name!");
      }

      if (this.isNeighbor(currentSpace, space)) {
        neighbors.add(currentSpace);
      }

    }

    // Doesn't overlap any existing spaces
    this.spaces.add(space);

    // Add the neighbors
    for (Space neighbor : neighbors) {
      neighbor.addNeighbor(space);
      space.addNeighbor(neighbor);
    }

  }

  /**
   * Get a space in the world by it's name.
   *
   * @param spaceName The name of the space to get
   * @return The corresponding space
   * @throws IllegalArgumentException If no space exists with the given name
   * @throws IllegalArgumentException If spaceName is null
   */
  private Space getSpaceByName(String spaceName) throws IllegalArgumentException {
    if (spaceName == null) {
      throw new IllegalArgumentException("Space name cannot be null!");
    }
    for (Space space : this.spaces) {
      if (space.getName().equalsIgnoreCase(spaceName)) {
        return space;
      }
    }
    throw new IllegalArgumentException(
        String.format("No space '%s' exists in the world!", spaceName));
  }

  /**
   * Get a item in the world by it's name.
   *
   * @param itemName The name of the item to get
   * @return The corresponding item
   * @throws IllegalArgumentException If no item exists with the given name
   * @throws IllegalArgumentException If itemName is null
   */
  private Item getItemByName(String itemName) throws IllegalArgumentException {
    if (itemName == null) {
      throw new IllegalArgumentException("Item name cannot be null!");
    }
    for (Item item : this.worldItems) {
      if (item.getName().equalsIgnoreCase(itemName)) {
        return item;
      }
    }
    throw new IllegalArgumentException(
        String.format("No item '%s' exists in the world!", itemName));
  }

  /**
   * Get a character on the board by their name.
   *
   * @param characterName The name of the character to get
   * @return The corresponding character
   * @throws IllegalArgumentException If the character doesn't exist in the world
   * @throws IllegalArgumentException If characterName is null
   */
  private ProtagonistCharacter getCharacterByName(String characterName)
      throws IllegalArgumentException {
    if (characterName == null) {
      throw new IllegalArgumentException("Character name cannot be null!");
    }

    for (ProtagonistCharacter character : this.protagonists) {
      if (character.getName().equalsIgnoreCase(characterName)) {
        return character;
      }
    }

    throw new IllegalArgumentException(
        String.format("No character %s exixts in the world!", characterName));
  }

  /**
   * Determine if two spaces overlap.
   *
   * @param space1 The first space being compared
   * @param space2 The second space being compares
   * @return True if they overlap, false otherwise
   */
  private boolean isOverlapping(Space space1, Space space2) {
    if (space1.getUpperLeftCorner().y > space2.getLowerRightCorner().y
        || space1.getLowerRightCorner().y < space2.getUpperLeftCorner().y
        || space1.getLowerRightCorner().x < space2.getUpperLeftCorner().x
        || space1.getUpperLeftCorner().x > space2.getLowerRightCorner().x) {
      return false;
    }
    return true;
  }

  /**
   * Determines whether or not a space is a neighbor of the given space.
   *
   * @param space Space to compare given space too.
   * @return True if neighbors, otherwise false
   */
  private boolean isNeighbor(Space space1, Space space2) {

    // Neighbor above
    if (space1.getLowerRightCorner().y == space2.getUpperLeftCorner().y - 1
        && space1.getUpperLeftCorner().x <= space2.getLowerRightCorner().x
        && space1.getLowerRightCorner().x >= space2.getUpperLeftCorner().x) {
      return true;
    }

    // Neighbor below
    if (space1.getUpperLeftCorner().y == space2.getLowerRightCorner().y + 1
        && space1.getUpperLeftCorner().x <= space2.getLowerRightCorner().x
        && space1.getLowerRightCorner().x >= space2.getUpperLeftCorner().x) {
      return true;
    }

    // Neighbor to the left
    if (space1.getLowerRightCorner().x == space2.getUpperLeftCorner().x - 1
        && space1.getUpperLeftCorner().y <= space2.getLowerRightCorner().y
        && space1.getLowerRightCorner().y >= space2.getUpperLeftCorner().y) {
      return true;
    }

    // Neighbor to the right
    if (space1.getUpperLeftCorner().x == space2.getLowerRightCorner().x + 1
        && space1.getUpperLeftCorner().y <= space2.getLowerRightCorner().y
        && space1.getLowerRightCorner().y >= space2.getUpperLeftCorner().y) {
      return true;
    }

    return false;
  }

  /**
   * Complete a player's turn. This will complete all the post turn actions.
   * 
   */
  private void completeTurn() {
    // Move target character
    this.targetCharacter.move();
    // Move the target pet
    this.targetPet.move();
    // Update current turn to next player
    int currentIndex = this.protagonists.indexOf(this.currentTurn);
    this.currentTurn = this.protagonists.get((currentIndex + 1) % this.protagonists.size());

    // Decrement the number of turns remaining
    this.turnsRemaining--;
  }

  /**
   * Returns a human readable description of a list of object names.
   *
   * @param objectType  The plural of the object being described (only written
   *                    when plural version appends an 's')
   * @param objectNames List of name of objects
   * @return String representing the objects
   */
  private String objectMultiplicityDescription(List<String> objectNames, String objectType) {
    int objectCount = objectNames.size();
    if (objectCount == 0) {
      return String.format("has no %s", objectType);
    }
    if (objectCount == 1) {
      return String.format("has 1 %s: %s", objectType.substring(0, objectType.length() - 1),
          objectNames.get(0));
    }
    return String.format("has %d %s: %s", objectCount, objectType,
        objectNames.stream().map(Object::toString).collect(Collectors.joining(", ")));

  }

  /**
   * Generate a path for the target character's pet to take.
   *
   * @param startingSpace The first space for the pet
   * @throws IllegalArgumentException If starting space is null
   */
  private List<Space> generatePetsPath(Space startingSpace) throws IllegalArgumentException {
    if (startingSpace == null) {
      throw new IllegalArgumentException("Starting space cannot be null!");
    }

    List<Space> visited = new ArrayList<Space>();
    this.generatePetsPathUtil(startingSpace, visited);
    return visited;

  }

  /**
   * Utility function to help generate the pet's path.
   *
   * @param startingSpace The first space in the current path iteration
   * @param visited       List of spaces already in pets path
   * @throws IllegalArgumentException If starting space is null
   */
  private void generatePetsPathUtil(Space startingSpace, List<Space> visited)
      throws IllegalArgumentException {
    if (startingSpace == null) {
      throw new IllegalArgumentException("Starting space cannot be null!");
    }
    visited.add(startingSpace);

    Space neighbor;
    for (String neighborName : startingSpace.viewNeighbors()) {
      neighbor = this.getSpaceByName(neighborName);
      if (!visited.contains(neighbor)) {
        this.generatePetsPathUtil(neighbor, visited);
      }
    }
  }

  /**
   * Determining whether a player can be seen by any other characters.
   *
   * @param character The character being tested
   * @return True if they can be seen, false otherwise
   */
  private boolean canBeSeen(ProtagonistCharacter character) {
    boolean seen = false;
    for (ProtagonistCharacter otherChar : this.protagonists) {
      if (otherChar.equals(character)) {
        // Player can't see their self
        continue;
      }
      if (otherChar.getCurrentSpace().equals(character.getCurrentSpace())) {
        // If another character is in the same space, the the character can always be
        // seen
        return true;
      }

      if (otherChar.canViewPlayer(character)) {
        seen = true;
      }

    }
    if (character.getCurrentSpace().equals(this.targetPet.getCurrentSpace())) {
      return false;
    }

    return seen;
  }

}
