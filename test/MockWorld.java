import character.ProtagonistCharacterTypes;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import world.WorldInterface;

/**
 * Mock implementation of the world model to help test the controller.
 * 
 */
public class MockWorld implements WorldInterface {
  private StringBuilder log;
  private final int uniqueCode;

  /**
   * Constructor for the mock world, defined by a log and unique code.
   *
   * @param log        StringBuilder that keeps track of actions sent to the mock
   *                   model
   * @param uniqueCode The unique code of the mock model.
   */
  public MockWorld(StringBuilder log, int uniqueCode) {
    this.log = log;
    this.uniqueCode = uniqueCode;
  }

  @Override
  public BufferedImage drawWorld() {
    log.append("draw world");
    BufferedImage result = new BufferedImage(600, 400, BufferedImage.TYPE_INT_RGB);
    return result;
  }

  @Override
  public int getRows() {
    log.append("get rows");
    return this.uniqueCode;
  }

  @Override
  public int getColumns() {
    log.append("get columns");
    return this.uniqueCode;
  }

  @Override
  public List<String> getSpaces() {
    log.append("get spaces");
    List<String> mockSpaces = new ArrayList<String>();
    mockSpaces.add(String.valueOf(this.uniqueCode));
    mockSpaces.add(String.valueOf(this.uniqueCode + 1));
    return mockSpaces;
  }

  @Override
  public List<String> viewNeighbors(String spaceName) throws IllegalArgumentException {
    log.append(String.format("view neighbors of %s", spaceName));
    List<String> mockNeighbors = new ArrayList<String>();
    mockNeighbors.add(String.valueOf(this.uniqueCode));
    mockNeighbors.add(String.valueOf(this.uniqueCode + 1));
    return mockNeighbors;
  }

  @Override
  public String getTurn() {
    log.append("get turn");
    return String.valueOf(this.uniqueCode);
  }

  @Override
  public boolean isComputer(String name) throws IllegalArgumentException {
    log.append(String.format("is %s computer", name));
    return false;
  }

  @Override
  public String getTargetCharacter() throws IllegalArgumentException {
    log.append("get target character");
    return String.valueOf(this.uniqueCode);
  }

  @Override
  public String getTargetCharacterSpace() {
    log.append("get target character space");
    return String.valueOf(this.uniqueCode);
  }

  @Override
  public String getProtagonistSpace(String name) throws IllegalArgumentException {
    log.append(String.format("get %s space", name));
    return String.valueOf(this.uniqueCode);
  }

  @Override
  public void moveProtagonistCharacter(String newSpace) throws IllegalArgumentException {
    log.append(String.format("move protagonist character to %s", newSpace));
  }

  @Override
  public String spaceDescription(String spaceName) throws IllegalArgumentException {
    log.append(String.format("space description of %s", spaceName));
    return String.valueOf(this.uniqueCode);
  }

  @Override
  public void addCharacter(ProtagonistCharacterTypes type, String name, int maxItems, String space)
      throws IllegalArgumentException, IllegalStateException {
    log.append(String.format("adding %s character with name: %s, maxItems: %d, space: %s", type,
        name, maxItems, space));
  }

  @Override
  public List<String> getProtagonists() {
    log.append(String.format("get protagonists"));
    List<String> protagonists = new ArrayList<String>();
    protagonists.add(String.valueOf(this.uniqueCode));
    protagonists.add(String.valueOf(this.uniqueCode + 1));
    return protagonists;
  }

  @Override
  public boolean isGameOver() {
    log.append("is game over");
    return false;
  }

  @Override
  public String doComputerTurn() throws IllegalStateException {
    log.append("do cpu turn");
    return String.valueOf(this.uniqueCode);
  }

  @Override
  public void grabItem(String itemName) throws IllegalArgumentException, IllegalStateException {
    log.append(String.format("grab %s", itemName));
  }

  @Override
  public String lookAround() throws IllegalStateException {
    log.append("look around");
    return String.valueOf(this.uniqueCode);
  }

  @Override
  public String describeCharacter(String characterName) throws IllegalArgumentException {
    log.append(String.format("describe %s", characterName));
    return String.valueOf(this.uniqueCode);
  }

  @Override
  public List<String> getCurrentCharacterItems() throws IllegalStateException {
    log.append(String.format("get current character's items"));
    List<String> items = new ArrayList<String>();
    items.add(String.valueOf(this.uniqueCode));
    items.add(String.valueOf(this.uniqueCode + 1));
    return items;
  }

  @Override
  public boolean attack(String weaponName) throws IllegalArgumentException, IllegalStateException {
    log.append(String.format("attacking with %s", weaponName));
    return false;
  }

  @Override
  public String getWinner() {
    log.append("get winner");
    return String.valueOf(this.uniqueCode);
  }

  @Override
  public void movePet(String newSpace) throws IllegalArgumentException {
    log.append(String.format("moving pet to %s", newSpace));
  }

  @Override
  public int getTargetCharacterHealth() throws IllegalStateException {
    log.append(String.format("get target character health"));
    return this.uniqueCode;
  }

}
