package aoc.day01;

import aoc.Input;
import aoc.Main;
import aoc.Solution;

public class Day01 implements Solution {

    public static void main(String[] args) {
        Main.run(new Day01());
    }

    @Override
    public Object part1(String input) {
        return Input.lines(input).size();
    }

    @Override
    public Object part2(String input) {
        return 0;
    }
}
