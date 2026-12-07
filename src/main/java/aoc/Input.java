package aoc;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

/**
 * Loads puzzle input from inputs/dayNN.txt.
 *
 * <p>If the file is missing and a session cookie is available, the input is downloaded once and
 * cached. Session cookie: env AOC_SESSION, or the file ~/.config/aoc/session (the "session" cookie
 * value from adventofcode.com in your browser). Year: env AOC_YEAR, default this year in December,
 * otherwise last year.
 */
public final class Input {

    private static final Path INPUT_DIR = Path.of("inputs");

    private Input() {}

    public static String forDay(int day) {
        Path file = INPUT_DIR.resolve("day%02d.txt".formatted(day));
        Path unpadded = INPUT_DIR.resolve("day%d.txt".formatted(day));
        if (Files.notExists(file) && Files.exists(unpadded)) {
            file = unpadded;
        }
        try {
            if (Files.notExists(file)) {
                download(day, file);
            }
            return Files.readString(file).stripTrailing();
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read " + file.toAbsolutePath(), e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }

    public static List<String> lines(String input) {
        return input.lines().toList();
    }

    public static int year() {
        String env = System.getenv("AOC_YEAR");
        if (env != null && !env.isBlank()) {
            return Integer.parseInt(env.trim());
        }
        LocalDate now = LocalDate.now();
        return now.getMonthValue() == 12 ? now.getYear() : now.getYear() - 1;
    }

    private static void download(int day, Path file) throws IOException, InterruptedException {
        String session = session();
        if (session == null) {
            throw new IOException("Missing " + file.toAbsolutePath()
                    + " - paste your input there, or set AOC_SESSION / ~/.config/aoc/session to download it");
        }
        String url = "https://adventofcode.com/%d/day/%d/input".formatted(year(), day);
        String agent = System.getenv().getOrDefault("AOC_USER_AGENT", "advent-of-code-java (personal input cache)");
        HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                .header("Cookie", "session=" + session)
                .header("User-Agent", agent)
                .GET()
                .build();
        HttpResponse<String> response;
        try (HttpClient client = HttpClient.newHttpClient()) {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        }
        if (response.statusCode() != 200) {
            throw new IOException("GET " + url + " -> HTTP " + response.statusCode()
                    + " (puzzle not unlocked yet, or session cookie expired)");
        }
        Files.createDirectories(file.getParent());
        Files.writeString(file, response.body());
        System.err.println("Downloaded " + url + " -> " + file);
    }

    private static String session() throws IOException {
        String env = System.getenv("AOC_SESSION");
        if (env != null && !env.isBlank()) {
            return env.trim();
        }
        Path f = Path.of(System.getProperty("user.home"), ".config", "aoc", "session");
        return Files.exists(f) ? Files.readString(f).trim() : null;
    }
}
