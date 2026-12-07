# meatball-subs
Java Console Football Simulator is a text-based, turn-based football game built in Java where the player coaches the Eagles against a computer-controlled Cowboys opponent. The program simulates realistic football rules, play calling, clock management, and probability-based outcomes across four 15-minute quarters.

Project Overview & Architecture
To keep our code organized and modular, we structured the project using object-oriented programming principles across three main classes:

Main.java: Serves as the entry point and user interface. It initializes a Scanner for user keyboard input, creates the Team objects, and runs the primary while (!game.isGameOver()) game loop. When the user has possession, it validates input (1–5) to prevent invalid play selections; when the opponent has possession, it triggers the computer's play-calling logic.

GameState.java: Acts as the core simulation engine. It tracks the quarter, game clock (clockSeconds), current down, yards to go, and field position (0 to 100 yards). It handles play execution, turnovers, field flips (100 - fieldPosition), touchbacks, halftime possession switches, and formatted scoreboard output using System.out.printf.

Team.java: Encapsulates each team's name and score, providing clean methods (getName(), getScore(), and addPoints()) so GameState can give points to whichever team currently holds possession.

Key Features & Logic
Probability-Driven Plays: Every offensive play uses java.util.Random to model realistic risk-versus-reward outcomes. For example, runs carry a 3% fumble risk for steady yardage (-1 to 9 yards), whereas deep passes carry an 8% interception risk and lower completion odds in exchange for 15 to 40 yards. Field goal success rates also change based on kick distance to the field goal.

Situational AI Opponent: The chooseComputerPlay() method evaluates down and field position on 4th down—attempting field goals within 50 yards, punting from its own territory, or going for a short pass when in opponent territory, while balancing runs and passes on 1st through 3rd downs.
