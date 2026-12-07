package aoc.day02;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class Day02Test {

    private final Day02 day = new Day02();

    // Examples from https://adventofcode.com/2026/day/2 (robot starts on red; waypoints repeat roygbv).
    // Each row runs as its own test, so a failure names the program that broke.
    @ParameterizedTest(name = "program {0} travels {1}")
    @CsvSource({
        "obbvb,  16",   // 1 + 3 + 6 + 1 + 5
        "roygbv, 11",   // 6 + 1 + 1 + 1 + 1 + 1
        "vbgyor, 30",   // 5 + 5 + 5 + 5 + 5 + 5
        "vvvvvv, 35",   // 5 + 6 + 6 + 6 + 6 + 6
    })
    void part1Examples(String program, long expected) {
        assertEquals(expected, ((Number) day.part1(program)).longValue());
    }

    // Part 2: rearrange the program so every move is the longest one still available.
    @ParameterizedTest(name = "program {0} rearranged travels {1}")
    @CsvSource({
        "rybryb,             32",   // rrbbyy: 6 + 6 + 4 + 6 + 4 + 6
        "vrvbvg,             33",   // rvvvbg
        "groovyyoyo,         55",
        "roygbvroygbvroygbv, 103",
    })
    void part2Examples(String program, long expected) {
        assertEquals(expected, ((Number) day.part2(program)).longValue());
    }
}
