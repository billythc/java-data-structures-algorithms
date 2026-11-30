import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    // 256 for standard ASCII character set
    private static final int ALPHABET_SIZE = 256;

    // Preprocessing function for the Bad Character Heuristic
    private static int[] preprocessBadCharacter(String pattern) {
        int[] badChar = new int[ALPHABET_SIZE];
        // Initialize all occurrences as -1
        for (int i = 0; i < ALPHABET_SIZE; i++) {
            badChar[i] = -1;
        }
        // Fill the actual value of last occurrence of a character
        for (int i = 0; i < pattern.length(); i++) {
            badChar[(int) pattern.charAt(i)] = i;
        }
        return badChar;
    }

    // Search function implementing the Bad Character Rule
    public static List<Integer> search(String text, String pattern) {
        List<Integer> foundIndices = new ArrayList<>();
        int m = pattern.length();
        int n = text.length();
        int[] badChar = preprocessBadCharacter(pattern);

        int shift = 0;
        while (shift <= (n - m)) {
            int j = m - 1;

            // Keep reducing j while characters of pattern and text are matching
            while (j >= 0 && pattern.charAt(j) == text.charAt(shift + j)) {
                j--;
            }

            if (j < 0) {
                // Pattern found!
                foundIndices.add(shift);
                // Shift the pattern so that the next character in text aligns with 
                // the last occurrence of it in pattern.
                shift += (shift + m < n) ? m - badChar[text.charAt(shift + m)] : 1;
            } else {
                // Shift the pattern based on the bad character rule
                shift += Math.max(1, j - badChar[text.charAt(shift + j)]);
            }
        }
        return foundIndices;
    }
    public static void main(String[] args) {
        String states = "Alabama, Alaska, Arizona, Arkansas, California, Colorado, Connecticut, " +
                "Delaware, Florida, Georgia, Hawaii, Idaho, Illinois, Indiana, Iowa, Kansas, " +
                "Kentucky, Louisiana, Maine, Maryland, Massachusetts, Michigan, Minnesota, " +
                "Mississippi, Missouri, Montana, Nebraska, Nevada, New Hampshire, New Jersey, " +
                "New Mexico, New York, North Carolina, North Dakota, Ohio, Oklahoma, Oregon, " +
                "Pennsylvania, Rhode Island, South Carolina, South Dakota, Tennessee, Texas, " +
                "Utah, Vermont, Virginia, Washington, West Virginia, Wisconsin, Wyoming";

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- State Search Menu ---");
            System.out.println("1) Display the text");
            System.out.println("2) Search");
            System.out.println("3) Exit program");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("\nUS States:");
                    System.out.println(states);
                    break;
                case "2":
                    System.out.print("Enter pattern to search for: ");
                    String pattern = scanner.nextLine();
                    if (pattern.isEmpty()) {
                        System.out.println("Pattern cannot be empty.");
                        break;
                    }
                    List<Integer> results = search(states, pattern);
                    if (results.isEmpty()) {
                        System.out.println("No matches found.");
                    } else {
                        System.out.println("Pattern found at indices: " + results);
                    }
                    break;
                case "3":
                    System.out.println("Exiting program...");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }
}