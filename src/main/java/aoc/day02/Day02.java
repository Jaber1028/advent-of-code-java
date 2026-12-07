package aoc.day02;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import aoc.Main;
import aoc.Solution;

public class Day02 implements Solution {

    class Node {
        char color;
        Node next;
        Node(char color) { this.color = color; }

        public Node move(char colori) {
            if (this.color != colori)  {
                return this.next.move(colori);
            }
            return this;
        }

    int distance(char target) {
        if (next.color == target) {
            return 1;                           // base case: the next node is it
        }
        return 1 + next.distance(target);       // one step, then keep going
}
}
   public Map<Character, Integer> counter (char[] input) {
        Map<Character, Integer> counted= new HashMap<Character,Integer>();

        for (int i = 0; i < input.length; i++) {
            counted.merge(input[i], 1, Integer::sum);
        }
        return counted;
    }

    public char chooser (Map<Character, Integer> counted, Node current) {
        int pos = COLORS.indexOf(current.color);
        for (int k = 0; k < 6; k++) {
            char candidate = COLORS.charAt((pos - k + 6) % 6);
            if (counted.getOrDefault(candidate, 0) > 0) {
                counted.merge(candidate, -1, Integer::sum);
                return candidate;

            }   // k=0 itself (6), k=1 one behind (5), ...
            // first candidate with count > 0 wins // biggest first
        }
        return 'x';
    }
    public int mover(char[] input, Node current) {
        Map<Character, Integer> counted = counter(input);
        int moved = 0;
        for (char c: input) {
            char chosen = chooser(counted, current);
            if (chosen != 'x') {
                moved += current.distance(chosen);
                current = current.move(chosen);
            }
        }
        return moved;
    }
    /** Waypoint colours in order; the pattern repeats forever. COLORS.indexOf('g') == 3. */

    private static final String COLORS = "roygbv";
    public static void main(String[] args) {
        Main.run(new Day02());
    }

    /** Total distance the robot travels, starting on red. */
    @Override
    public Object part1(String input) {
        Node red = new Node('r');
        Node orange = new Node('o');
        red.next = orange;
        Node yellow = new Node('y');
        orange.next = yellow;
        Node green = new Node('g');
        yellow.next = green;
        Node blue = new Node('b');
        green.next = blue;
        Node violet = new Node('v');
        blue.next = violet;
        violet.next = red;
        String program = input.replaceAll("\\s", "");
        Node current = red;
        int distance = 0;
        for (int i = 0; i < program.length(); i++) {
            char c = program.charAt(i);
            distance += current.distance(c);
            current = current.move(c);
        }
        return distance;
    }

    @Override
    public Object part2(String input) {
        Node red = new Node('r');
        Node orange = new Node('o');
        red.next = orange;
        Node yellow = new Node('y');
        orange.next = yellow;
        Node green = new Node('g');
        yellow.next = green;
        Node blue = new Node('b');
        green.next = blue;
        Node violet = new Node('v');
        blue.next = violet;
        violet.next = red;
        char[] program = input.replaceAll("\\s", "").toCharArray();
        Node current = red;
        int distance = 0;

        return mover(program, current);
    }
}
