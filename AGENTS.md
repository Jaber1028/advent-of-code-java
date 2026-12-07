# Agent notes

Personal Advent of Code solutions in Java 25 with Maven and JUnit 6.

- One package per day: `src/main/java/aoc/dayNN/DayNN.java` implements `aoc.Solution`
  (`part1(String)`, `part2(String)`); tests in `src/test/java/aoc/dayNN/DayNNTest.java`
  check the puzzle's example.
- New day: `./new-day.sh N`. Run: `./run.sh N`. Example tests: `./run.sh test N`.
  All tests: `mvn -q test`.
- JDK: `/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home` (set as JAVA_HOME in
  ~/.zprofile). `/usr/libexec/java_home` does not see it; that is expected.
- `inputs/` holds personal puzzle inputs and is git-ignored. Never commit or print them in full.
- This is a learning exercise: explain and hint when asked; only write a full solution when the
  user asks for one.
