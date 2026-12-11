# CS 5010 Semester Project

This repo represents the coursework for CS 5010, the Spring 2022 Edition!

**Name:** James Gordon White

**Email:** white.jame@northeastern.edu

**Preferred Name:** Gordon White



### About/Overview

This project contains a world with spaces and a target character.  The target character can move from space to space in the world.
A space may contain items which have certain damage values.



### List of Features

 - World Generation from a text file
 - A target character in the world
 - Spaces in the world that may contain items
 - Spaces have neighbors if they have adjacent walls
 - Spaces may see into neighboring spaces (see what item they contain)
 - Target character moves from space to space in the world
 - Protagonist (Human and Computer) players added
 - Protagonists can move between spaces and pick up items
 - World Controller added so user's can play the game from the command line
 - Target Pet makes rooms that is occupies invisible to players
 - Players may attack the target character if they are in the same room
 - If players attack while not holding any items they will attempt an eye poke on the target character for 1 damage
 - Attacks are unsuccesful if seen by another player



### How to Run

To run this program, there is a supplied executable JAR file in the res folder.  This program was written using Java 11 which will be needed 
in order to run it.

To run the program cd into the res directory and run the executable jar file.
    `java -jar Milestone3Runnable.jar <yourTextFile.txt> <numberOfTurns>`



### How to Use the Program

After running the program an image of your world will be added into the res folder with the name
`<yourTextFileName>WorldImage.jpg`.  This will allow you to view all the spaces in your world.



### Example Runs

There are two example runs in the res/exampleRuns folder.
 1) Generated with  `java -jar Milestone2Runnable.jar mansion.txt 10`.  This produced the mansionWorldImage.jpg file.
    - This is the example from the class assignment.
    - There is an example game using the mansion board which can be seen in the res folder called `mansionGameplay.txt`


 2) Generated with  `java -jar Milestone2Runnable.jar SLUWorld.txt 10`.  This produced the SLUWorldWorldImage.jpg file.
    - This world represents the campus of St. Lawrence University, starring a campus favorite, the albino squirrel as the target character.

 3) `computerWinner.txt` - demostrates a computer player picking up an item and killing the target player to win the game.

 4) `playerWinner.txt` - demostrates a human player picking up an item and killing the target player to win the game.

  4) `noWinnerGameplay.txt` - demostrates a game in which time expired and nobody won.  This gameplay also demostrates how the target pet affects the visibility of the different spaces in the game and the extra credit of the pet moving via a DFS around the world.




### Design/Model Changes

Document what changes you have made from earlier designs. Why did you make those changes? Keep an on-going list using some form of versioning so it is clear when these changes occurred.

Milestone 2 Version:

    - Protagonist (Human and Computer) Players added
    - Protagonists can move between spaces and pick up items in the spaces
    - Controller added so a user can interact with the game through the command line
    - Adjusted return values to return names of all objects instead of the object's themselves to support information hiding
    - Mock World model created to test the inputs of the controller

Milestone 3 Version:

    - Target Pet added to the world
    - Target pet makes it's current space invisible to players
    - Players can attack the target character with an item or an eye poke (if not holding any items)
    - Items removed from the game after attacking

### Assumptions

This assumes users know the format of the text file to produce a world.



### Limitations

If there are exceptions thrown by the Driver, the program will quit giving the user no option to try and correct their text file
other than editing it and retrying the build.



### Citations

Be sure to cite your sources. A good guideline is if you take more than three lines of code from some source, you must include the information on where it came from. Citations should use proper [IEEE citation guidelines](https://ieee-dataport.org/sites/default/files/analysis/27/IEEE Citation Guidelines.pdf) and should include references (websites, papers, books, or other) for ***any site that you used to research a solution***. For websites, this includes name of website, title of the article, the url, and the date of retrieval**.** Citations should also include a qualitative description of what you used, and what you changed/contributed.
