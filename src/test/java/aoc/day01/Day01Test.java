package aoc.day01;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Day01Test {

    // Paste the example from the puzzle text here.
    private static final String EXAMPLE = """
            line one
            line two
            line three
            """;

    private final Day01 day = new Day01();

    @Test
    void part1Example() {
        assertEquals(3, day.part1(EXAMPLE));
    }

    @Test
    void part2Example() {
        assertEquals(0, day.part2(EXAMPLE));
    }
}
