import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import control.WorldConsoleController;
import control.WorldController;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import world.WorldInterface;

/**
 * World Console Controller test class to test implementation of World Console
 * Controller.
 * 
 */
public class TestWorldConsoleController {

  /**
   * Join list of string commands with new line character.
   *
   * @param commands List of commands
   * @return Joined command spaced out with new line characters
   */
  private String joinCommands(List<String> commands) {
    StringBuilder controllerCommand = new StringBuilder();
    for (String cmd : commands) {
      controllerCommand.append(cmd);
      controllerCommand.append("\n");
    }

    // Quit the game
    controllerCommand.append("q");

    return controllerCommand.toString();
  }

  /**
   * Test add player character.
   *
   * @throws IOException If unable to write to output
   */
  @Test
  public void testAddPlayerCharacter() throws IOException {
    StringBuffer out = new StringBuffer();
    List<String> cmd = new ArrayList<String>();
    cmd.add("add");
    cmd.add("player");
    cmd.add("test");
    cmd.add("3");
    cmd.add("kitchen");
    Reader in = new StringReader(this.joinCommands(cmd));

    StringBuilder log = new StringBuilder();
    WorldInterface model = new MockWorld(log, 1234321);
    WorldController controller = new WorldConsoleController(in, out);
    controller.playGame(model);

    assertEquals("adding PLAYER character with name: test, maxItems: 3, space: kitchen",
        log.toString());
  }

  /**
   * Test add computer character.
   *
   * @throws IOException If unable to write to output
   */
  @Test
  public void testAddComputerCharacter() throws IOException {
    StringBuffer out = new StringBuffer();

    List<String> cmd = new ArrayList<String>();
    cmd.add("add");
    cmd.add("cpu");
    cmd.add("comp");
    cmd.add("3");
    cmd.add("kitchen");
    Reader in = new StringReader(this.joinCommands(cmd));

    StringBuilder log = new StringBuilder();
    WorldInterface model = new MockWorld(log, 1234321);
    WorldController controller = new WorldConsoleController(in, out);
    controller.playGame(model);

    assertEquals("adding COMPUTER character with name: comp, maxItems: 3, space: kitchen",
        log.toString());
  }

  /**
   * Test move player character.
   *
   * @throws IOException If unable to write to output
   */
  @Test
  public void testMovePlayerCharacter() throws IOException {
    StringBuffer out = new StringBuffer();

    List<String> cmd = new ArrayList<String>();
    cmd.add("add");
    cmd.add("player");
    cmd.add("test");
    cmd.add("3");
    cmd.add("kitchen");
    cmd.add("start");
    cmd.add("move");
    cmd.add("parlor");
    Reader in = new StringReader(this.joinCommands(cmd));

    StringBuilder log = new StringBuilder();
    WorldInterface model = new MockWorld(log, 1234321);
    WorldController controller = new WorldConsoleController(in, out);
    controller.playGame(model);

    assertTrue(log.toString().contains("move protagonist character to parlor"));
  }

  /**
   * Test player character grab item.
   *
   * @throws IOException If unable to write to output
   */
  @Test
  public void testPlayerCharacterGrabItem() throws IOException {
    StringBuffer out = new StringBuffer();

    List<String> cmd = new ArrayList<String>();
    cmd.add("add");
    cmd.add("player");
    cmd.add("test");
    cmd.add("3");
    cmd.add("kitchen");
    cmd.add("start");
    cmd.add("grab");
    cmd.add("Sharp Knife");
    Reader in = new StringReader(this.joinCommands(cmd));

    StringBuilder log = new StringBuilder();
    WorldInterface model = new MockWorld(log, 1234321);
    WorldController controller = new WorldConsoleController(in, out);
    controller.playGame(model);

    assertTrue(log.toString().contains("grab Sharp Knife"));
  }

  /**
   * Test player character look around.
   *
   * @throws IOException If unable to write to output
   */
  @Test
  public void testPlayerCharacterLookAround() throws IOException {
    StringBuffer out = new StringBuffer();

    List<String> cmd = new ArrayList<String>();
    cmd.add("add");
    cmd.add("player");
    cmd.add("test");
    cmd.add("3");
    cmd.add("kitchen");
    cmd.add("start");
    cmd.add("look");
    Reader in = new StringReader(this.joinCommands(cmd));

    StringBuilder log = new StringBuilder();
    WorldInterface model = new MockWorld(log, 1234321);
    WorldController controller = new WorldConsoleController(in, out);
    controller.playGame(model);

    assertTrue(log.toString().contains("look around"));
  }

  /**
   * Test describe character.
   *
   * @throws IOException If unable to write to output
   */
  @Test
  public void testDescribePlayer() throws IOException {
    StringBuffer out = new StringBuffer();

    List<String> cmd = new ArrayList<String>();
    cmd.add("add");
    cmd.add("player");
    cmd.add("test");
    cmd.add("3");
    cmd.add("kitchen");
    cmd.add("start");
    cmd.add("describe");
    cmd.add("test");
    Reader in = new StringReader(this.joinCommands(cmd));

    StringBuilder log = new StringBuilder();
    WorldInterface model = new MockWorld(log, 1234321);
    WorldController controller = new WorldConsoleController(in, out);
    controller.playGame(model);

    assertTrue(log.toString().contains("describe test"));
  }

  /**
   * Test display space.
   *
   * @throws IOException If unable to write to output
   */
  @Test
  public void testDisplaySpace() throws IOException {
    StringBuffer out = new StringBuffer();

    List<String> cmd = new ArrayList<String>();
    cmd.add("add");
    cmd.add("player");
    cmd.add("test");
    cmd.add("3");
    cmd.add("kitchen");
    cmd.add("display");
    cmd.add("dining hall");
    Reader in = new StringReader(this.joinCommands(cmd));

    StringBuilder log = new StringBuilder();
    WorldInterface model = new MockWorld(log, 1234321);
    WorldController controller = new WorldConsoleController(in, out);
    controller.playGame(model);

    assertTrue(log.toString().contains("space description of dining hall"));
  }

  /**
   * Test save world command.
   *
   * @throws IOException If unable to write to output
   */
  @Test
  public void testSaveWorld() throws IOException {
    StringBuffer out = new StringBuffer();

    List<String> cmd = new ArrayList<String>();
    cmd.add("add");
    cmd.add("player");
    cmd.add("test");
    cmd.add("3");
    cmd.add("kitchen");
    cmd.add("start");
    cmd.add("save");
    Reader in = new StringReader(this.joinCommands(cmd));

    StringBuilder log = new StringBuilder();
    WorldInterface model = new MockWorld(log, 1234321);
    WorldController controller = new WorldConsoleController(in, out);
    controller.playGame(model);

    assertTrue(log.toString().contains("draw world"));
  }

  /**
   * Test move pet command.
   *
   * @throws IOException If unable to write to output
   */
  @Test
  public void testMovePet() throws IOException {
    StringBuffer out = new StringBuffer();

    List<String> cmd = new ArrayList<String>();
    cmd.add("add");
    cmd.add("player");
    cmd.add("test");
    cmd.add("3");
    cmd.add("kitchen");
    cmd.add("start");
    cmd.add("pet");
    cmd.add("kitchen");

    Reader in = new StringReader(this.joinCommands(cmd));

    StringBuilder log = new StringBuilder();
    WorldInterface model = new MockWorld(log, 1234321);
    WorldController controller = new WorldConsoleController(in, out);
    controller.playGame(model);

    assertTrue(log.toString().contains("moving pet to kitchen"));
  }
  
  /**
   * Test attack command with no items.
   *
   * @throws IOException If unable to write to output
   */
  @Test
  public void testAttackNoItems() throws IOException {
    StringBuffer out = new StringBuffer();

    List<String> cmd = new ArrayList<String>();
    cmd.add("add");
    cmd.add("player");
    cmd.add("test");
    cmd.add("3");
    cmd.add("kitchen");
    cmd.add("start");
    cmd.add("attack");
    cmd.add("1234321");

    Reader in = new StringReader(this.joinCommands(cmd));

    StringBuilder log = new StringBuilder();
    WorldInterface model = new MockWorld(log, 1234321);
    WorldController controller = new WorldConsoleController(in, out);
    controller.playGame(model);

    assertTrue(log.toString().contains("attacking with 1234321"));
  }

}
