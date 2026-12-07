# Advent of Code in Java

Java 25 (Homebrew `openjdk@25`), Maven, JUnit 6.

## Daily loop

```bash
./new-day.sh 2          # creates aoc/day02/Day02.java + Day02Test.java
# paste the puzzle example into Day02Test.EXAMPLE, set the expected answers
./run.sh test 2         # run the example tests
./run.sh 2              # run against inputs/day02.txt
```

In Bob: open this folder, open `DayNN.java`, and click **Run** / **Debug** above `main`,
or **Run Test** above a test method.

## Inputs

Put your input in `inputs/dayNN.txt` or `inputs/dayN.txt` (git-ignored), or let it download automatically:
copy the `session` cookie from adventofcode.com (browser dev tools, Application, Cookies) into

```
~/.config/aoc/session
```

`AOC_YEAR` overrides the year (default: this year in December, else last year).
