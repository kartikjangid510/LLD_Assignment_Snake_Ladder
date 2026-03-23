
### Snake And Ladder - LLD Implementation

This repository contains an interview-style, low-level design implementation of a Snake and Ladder game in Java.

Build and run (plain Java, no Maven/Gradle):

Compile and run with JDK installed:

```bash
./build.sh
./run.sh       # default players: Alice Bob Charlie
# or run directly after build:
# java -cp out com.snakeandladder.Main Alice Bob
```

Default run uses players: Alice, Bob, Charlie. You can pass player names as program arguments.

Design notes:
- Uses Strategy pattern (MoveStrategy) to encapsulate movement rules.
- Uses Factory pattern (BoardFactory, GameFactory) to assemble board and game.
- `Queue<Player>` is used for turn management.

