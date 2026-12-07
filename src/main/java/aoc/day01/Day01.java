package aoc.day01;

import aoc.Input;
import aoc.Main;
import aoc.Solution;

import java.util.*;

public class Day01 implements Solution {
    public Map<Integer, Integer> counter (int[] input) {
        Map<Integer, Integer> counted= new HashMap<Integer,Integer>();

        for (int i = 0; i < input.length; i++) {
            counted.merge(input[i], 1, Integer::sum);
        }
        return counted;
    }

    public int[] sorter (Map<Integer, Integer> counted, boolean first) {
        List<Map.Entry<Integer, Integer>> entries = new ArrayList<>(counted.entrySet());

        entries.sort(Map.Entry.<Integer, Integer>comparingByValue().reversed()); // biggest first
        if (first) {
        return new int[] {entries.get(0).getKey(), entries.get(1).getKey(), entries.get(2).getKey()};
        }
        return new int[] {entries.get(entries.size() - 1).getKey(), entries.get(entries.size() - 2).getKey(), entries.get(entries.size() - 3).getKey()};
    }

    public int product(int[] input) {
        return input[0] * input[1] * input[2];
    }

    public static void main(String[] args) {
        Main.run(new Day01());
    }

    /** Multiply together the three IDs that appear most often. */
    @Override
    public Object part1(String input) {
        var ids = Input.lines(input);
        int[] nums = ids.stream().mapToInt(s -> Integer.parseInt(s.trim())).toArray();
        // TODO: count how often each ID appears, take the top three, multiply them.
        return product(sorter(counter(nums), true));
    }

    @Override
    public Object part2(String input) {
        var ids = Input.lines(input);
        int[] nums = ids.stream().mapToInt(s -> Integer.parseInt(s.trim())).toArray();
        return product(sorter(counter(nums), false));
    }
}
