package control;

import control.commands.AddCharacter;
import control.commands.Attack;
import control.commands.DescribeCharacter;
import control.commands.DisplaySpace;
import control.commands.GrabItem;
import control.commands.LookAround;
import control.commands.MoveCharacter;
import control.commands.MovePet;
import control.commands.SaveWorldImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import world.WorldInterface;

/**
 * A controller class that allows users to play the board game.
 *
 */
public class WorldConsoleController implements WorldController {

  private final Appendable out;
  private final Scanner scan;
  private Map<String, Function<Scanner, WorldCommand>> setupCommands;
  private Map<String, Function<Scanner, WorldCommand>> gameCommands;

  /**
   * Constructor for the controller.
   *
   * @param in  the source to read from
   * @param out the target to print to
   */
  public WorldConsoleController(Readable in, Appendable out) {
    if (in == null || out == null) {
      throw new IllegalArgumentException("Readable and Appendable can't be null");
    }
    this.out = out;
    this.scan = new Scanner(in);
    this.setupCommands = new HashMap<>();
    this.setupCommands.put("add", s -> new AddCharacter(this.scan, this.out));
    this.setupCommands.put("display", s -> new DisplaySpace(this.scan, this.out));

    this.gameCommands = new HashMap<>();
    this.gameCommands.put("move", s -> new MoveCharacter(this.scan, this.out));
    this.gameCommands.put("grab", s -> new GrabItem(this.scan, this.out));
    this.gameCommands.put("look", s -> new LookAround());
    this.gameCommands.put("describe", s -> new DescribeCharacter(this.scan, this.out));
    this.gameCommands.put("save", s -> new SaveWorldImage());
    this.gameCommands.put("attack", s -> new Attack(this.scan, this.out));
    this.gameCommands.put("pet", s -> new MovePet(this.scan, this.out));
  }

  @Override
  public void playGame(WorldInterface m) throws IllegalArgumentException {
    if (m == null) {
      throw new IllegalArgumentException("m cannot be null!");
    }

    try {
      WorldCommand c;
      this.out.append("Create one or more character(s).\n");
      this.out.append("Type 'add' to start creating a character.\n");
      this.out.append("Type 'display' to view any space in the world.\n");
      this.out.append("When you are finished, type 'start' to begin the game!\n");

      while (scan.hasNext()) {

        String in = scan.next();
        if ("q".equalsIgnoreCase(in) || "quit".equalsIgnoreCase(in)) {
          this.out.append("Game has been quit!");
          return;
        }

        if ("start".equalsIgnoreCase(in)) {
          if (m.getProtagonists().size() == 0) {
            this.out.append("Cannot start the game until at least one character has been added!");
            continue;
          }
          // Break out of the setup loop
          break;
        }

        Function<Scanner, WorldCommand> cmd = this.setupCommands.getOrDefault(in, null);
        if (cmd == null) {
          this.out.append("Unknown command!");
          continue;
        } else {
          try {
            c = cmd.apply(scan);
            c.go(m);
          } catch (IllegalArgumentException | IllegalStateException e) {
            this.out.append(String.format("%s\n", e.getMessage()));
            this.out.append("Character was not added, type 'add' to try to add another!\n");
            continue;
          }

          this.out.append(String.format("%s\n", c.success()));
          this.out.append("Type 'add' to add another character\n");
        }
      }

      // The game has been setup, now let's play
      String currentTurn;
      String characterCurrentSpace;
      while (!m.isGameOver()) {
        currentTurn = m.getTurn();
        characterCurrentSpace = m.getProtagonistSpace(currentTurn);

        // If it's the computer turn, just do the move for them
        if (m.isComputer(currentTurn)) {
          this.out.append(String.format("%s\n", m.doComputerTurn()));
          continue;
        }

        // If it is the players turn, let them know
        this.out.append(String.format("%s, it is your turn!\n", currentTurn));
        String currentSpaceDescription = m.spaceDescription(characterCurrentSpace);
        this.out.append(String.format("You are currently in: %s\n", currentSpaceDescription));
        this.out
            .append(String.format("The target character is in: %s\n", m.getTargetCharacterSpace()));

        while (scan.hasNext()) {

          String in = scan.next();
          if ("q".equalsIgnoreCase(in) || "quit".equalsIgnoreCase(in)) {
            this.out.append("Game has been quit!");
            return;
          }

          Function<Scanner, WorldCommand> cmd = this.gameCommands.getOrDefault(in, null);
          if (cmd == null) {
            this.out.append("Unknown command!");
            continue;
          } else {
            try {
              c = cmd.apply(scan);
              c.go(m);
            } catch (IllegalArgumentException | IllegalStateException e) {
              this.out.append(String.format("%s\nPlease try another move!\n", e.getMessage()));
              continue;
            }

            this.out.append(String.format("%s\n", c.success()));
            break;
          }
        }
      }

      this.out.append("Game is over!\n");

      String winner = m.getWinner();
      if (winner == null) {
        this.out.append("Nobody won!");
      } else {
        this.out.append(String.format("%s won the game!", winner));
      }

      return;

    } catch (IOException e) {
      throw new IllegalStateException("An error occured writing the result");
    }

  }

}
