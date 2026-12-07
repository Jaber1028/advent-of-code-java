package aoc.day01;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class Day01Test {

    // Example from https://adventofcode.com/2026/day/1
    private static final String EXAMPLE = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
            """;

    private final Day01 day = new Day01();

    @Test
    void part1Example() {
        // Three most common IDs are 76, 57 and 43; 76 * 57 * 43 = 186276.
        assertEquals(186276L, ((Number) day.part1(EXAMPLE)).longValue());
    }

    @Disabled("Part 2 unlocks after part 1: paste its example answer here, then remove @Disabled")
    @Test
    void part2Example() {
        assertEquals(0L, ((Number) day.part2(EXAMPLE)).longValue());
    }
}
