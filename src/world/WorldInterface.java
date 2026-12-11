package world;

import character.ProtagonistCharacterTypes;
import java.awt.image.BufferedImage;
import java.util.List;

/**
 * A World interface represents a world. Classes that implement this interface
 * will vary depending upon the type of world they are creating.
 */
public interface WorldInterface {

  /**
   * Draw the world.
   *
   * @return A buffered image representing the world
   */
  public BufferedImage drawWorld();

  /**
   * Get the number of rows in the world.
   *
   * @return The number of rows in the world
   */
  public int getRows();

  /**
   * Get the number of columns in the world.
   *
   * @return The number of columns in the world
   */
  public int getColumns();

  /**
   * Get the spaces in the world.
   *
   * @return The names of the spaces in the world
   */
  public List<String> getSpaces();

  /**
   * Display neighbors of a space.
   *
   * @param spaceName The name of the space to show the neighbors of
   * @return A list of neighboring spaces's names
   * @throws IllegalArgumentException If the space doesn't exist in the world
   */
  public List<String> viewNeighbors(String spaceName) throws IllegalArgumentException;

  /**
   * Get which character's turn it is.
   *
   * @return The character whose turn it is.
   */
  public String getTurn();

  /**
   * Get whether a character is a computer or not.
   *
   * @param name The name of the character
   * @return True if the character is a cpu, false otherwise.
   * @throws IllegalArgumentException If character with given name is not in the
   *                                  world
   */
  public boolean isComputer(String name) throws IllegalArgumentException;

  /**
   * Get the target character of the world.
   *
   * @return The target character of the world.
   * @throws IllegalArgumentException If the character doesn't exist in the world
   */
  public String getTargetCharacter() throws IllegalArgumentException;

  /**
   * Get the space of the target character.
   *
   * @return The name of the space the character is in
   */
  public String getTargetCharacterSpace();

  /**
   * Get the name of the space a character is in.
   *
   * @param name The name of the character you are searching for
   * @return The name of the space
   * @throws IllegalArgumentException If the character doesn't exist in the world.
   */
  public String getProtagonistSpace(String name) throws IllegalArgumentException;

  /**
   * Move a protagonist character in the world.
   *
   * @param newSpace The name of the new space to move to
   * @throws IllegalArgumentException If the new space is not a neighbor of the
   *                                  character's current space
   */
  public void moveProtagonistCharacter(String newSpace) throws IllegalArgumentException;

  /**
   * Display information about a space.
   *
   * @param spaceName The name of the space to show the description for
   * @return The description of the space
   * @throws IllegalArgumentException If the space doesn't exist in the world
   */
  public String spaceDescription(String spaceName) throws IllegalArgumentException;

  /**
   * Add a character to the world.
   *
   * @param type     The type of the character
   * @param name     The name of the character
   * @param maxItems The max number of items the character can hold
   * @param space    The name of the space they will start on
   * @throws IllegalArgumentException If type is null
   * @throws IllegalArgumentException If name is blank
   * @throws IllegalArgumentException If maxItems is less than 1
   * @throws IllegalArgumentException If space name is not a space on the board
   * @throws IllegalArgumentException If the character's name is already taken
   * @throws IllegalStateException    If a character with that name is already in
   *                                  the world
   */
  public void addCharacter(ProtagonistCharacterTypes type, String name, int maxItems, String space)
      throws IllegalArgumentException, IllegalStateException;

  /**
   * Get the protagnoist characters in the world.
   *
   * @return The names of the protagonist characters in the world
   */
  public List<String> getProtagonists();

  /**
   * Determine whether or not the game is over.
   *
   * @return True if the game is over, false otherwise
   */
  public boolean isGameOver();

  /**
   * Do a turn for the computer player.
   *
   * @return A description of what the computer did.
   * @throws IllegalStateException If it is not a computer player's turn.
   */
  public String doComputerTurn() throws IllegalStateException;

  /**
   * The character who's turn it is, will grab an item.
   *
   * @param itemName The name of the item to grab.
   * @throw IllegalArgumentException if the item doesn't exist in the game
   * @throw IllegalStateException if it's no one's turn
   */
  public void grabItem(String itemName) throws IllegalArgumentException, IllegalStateException;

  /**
   * The character who's turn it is, will look around.
   *
   * @return The description of neighboring spaces
   * @throw IllegalStateException if it's no one's turn
   */
  public String lookAround() throws IllegalStateException;

  /**
   * Describe a character.
   *
   * @param characterName The name of the character to describe
   * @return The description of the character
   * @throws IllegalArgumentException If the character does not exist in the world
   */
  public String describeCharacter(String characterName) throws IllegalArgumentException;

  /**
   * Get a list of the names of the weapons the character whose turn it is, is
   * holding.
   *
   * @return List of the current character's items
   * @throws IllegalStateException If it is no one's turn
   */
  public List<String> getCurrentCharacterItems() throws IllegalStateException;

  /**
   * Attempt to attack the target character with a given item.
   *
   * @param weaponName The name of the weapon being used in the attack (null if
   *                   eye poke)
   * @return True if the attack was successful, false otherwise
   * @throws IllegalArgumentException If the weapon is given and is not being held
   *                                  by the player
   * @throws IllegalStateException    If the player is not in the same space as
   *                                  the target character
   */
  public boolean attack(String weaponName) throws IllegalArgumentException, IllegalStateException;

  /**
   * Get the winner of the game.
   *
   * @return The name of the character who won. Null if nobody won
   */
  public String getWinner();

  /**
   * Move the target pet to a new space.
   *
   * @throws IllegalArgumentException If space is null
   * @throws IllegalArgumentException If the newSpace is not in the world
   */
  public void movePet(String newSpace) throws IllegalArgumentException;

  /**
   * Get the health of the target character.
   *
   * @return The health of the target character
   * @throws IllegalStateException If there is no target character in the world
   */
  public int getTargetCharacterHealth() throws IllegalStateException;
}
