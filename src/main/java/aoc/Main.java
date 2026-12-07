package aoc;

import java.lang.reflect.InvocationTargetException;

/**
 * Runs a day: {@code ./run.sh 3} or {@code mvn -q compile exec:java -Dexec.args="3"}.
 * Each DayNN class also has its own main, so the Run button in the editor works too.
 */
public final class Main {

    private Main() {}

    public static void main(String[] args) throws ReflectiveOperationException {
        if (args.length == 0) {
            System.err.println("usage: run.sh <day>");
            System.exit(2);
        }
        int day = Integer.parseInt(args[0]);
        String name = "aoc.day%02d.Day%02d".formatted(day, day);
        try {
            run((Solution) Class.forName(name).getDeclaredConstructor().newInstance());
        } catch (ClassNotFoundException e) {
            System.err.println("No " + name + " yet - create it with ./new-day.sh " + day);
            System.exit(1);
        } catch (InvocationTargetException e) {
            throw new IllegalStateException(e.getCause());
        }
    }

    public static void run(Solution solution) {
        int day = Integer.parseInt(solution.getClass().getSimpleName().replaceAll("\\D", ""));
        String input = Input.forDay(day);
        timed("Day %d part 1".formatted(day), () -> solution.part1(input));
        timed("Day %d part 2".formatted(day), () -> solution.part2(input));
    }

    private static void timed(String label, java.util.function.Supplier<Object> part) {
        long start = System.nanoTime();
        Object answer = part.get();
        long ms = (System.nanoTime() - start) / 1_000_000;
        System.out.printf("%s: %s   (%d ms)%n", label, answer, ms);
    }
}
