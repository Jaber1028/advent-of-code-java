package aoc.day01;

import aoc.Input;
import aoc.Main;
import aoc.Solution;

public class Day01 implements Solution {

    public static void main(String[] args) {
        Main.run(new Day01());
    }

    /** Multiply together the three IDs that appear most often. */
    @Override
    public Object part1(String input) {
        var ids = Input.lines(input);
        // TODO: count how often each ID appears, take the top three, multiply them.
        return 0L;
    }

    @Override
    public Object part2(String input) {
        return 0;
    }
}
