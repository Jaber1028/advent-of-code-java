#!/usr/bin/env bash
# Create src/main/java/aoc/dayNN/DayNN.java and its test from a blank template.
#   ./new-day.sh 2
set -euo pipefail
cd "$(dirname "$0")"
[ $# -eq 1 ] || { echo "usage: $0 <day>" >&2; exit 2; }
nn=$(printf '%02d' "$((10#$1))")
main="src/main/java/aoc/day$nn/Day$nn.java"
test="src/test/java/aoc/day$nn/Day${nn}Test.java"
[ -e "$main" ] && { echo "$main already exists" >&2; exit 1; }
mkdir -p "$(dirname "$main")" "$(dirname "$test")"

cat > "$main" <<EOF
package aoc.day$nn;

import aoc.Input;
import aoc.Main;
import aoc.Solution;

public class Day$nn implements Solution {

    public static void main(String[] args) {
        Main.run(new Day$nn());
    }

    @Override
    public Object part1(String input) {
        var lines = Input.lines(input);
        return 0;
    }

    @Override
    public Object part2(String input) {
        return 0;
    }
}
EOF

cat > "$test" <<EOF
package aoc.day$nn;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class Day${nn}Test {

    // Paste the example from the puzzle text here.
    private static final String EXAMPLE = """
            """;

    private final Day$nn day = new Day$nn();

    @Test
    void part1Example() {
        assertEquals(0L, ((Number) day.part1(EXAMPLE)).longValue());
    }

    @Disabled("Part 2 unlocks after part 1: paste its example answer here, then remove @Disabled")
    @Test
    void part2Example() {
        assertEquals(0L, ((Number) day.part2(EXAMPLE)).longValue());
    }
}
EOF
echo "created $main"
echo "created $test"
