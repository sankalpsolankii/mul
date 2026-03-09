import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * MultiplicationTableApp
 * A robust Java program to generate, display, and save multiplication grids.
 */
public class MultiplicationTableApp {

    private int limit;

    // Constructor
    public MultiplicationTableApp(int limit) {
        this.limit = limit;
    }

    /**
     * Generates the multiplication grid as a formatted String.
     */
    public String generateGrid() {
        StringBuilder sb = new StringBuilder();
        sb.append("Multiplication Grid (1 to ").append(limit).append(")\n");
        sb.append("=".repeat(limit * 6)).append("\n");

        for (int row = 1; row <= limit; row++) {
            for (int col = 1; col <= limit; col++) {
                // %-5d means: integer, left-aligned, 5 spaces wide
                sb.append(String.format("%-5d", row * col));
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    /**
     * Saves the string content to a local file.
     */
    public void saveToFile(String content, String fileName) {
        try (PrintWriter out = new PrintWriter(new FileWriter(fileName))) {
            out.println(content);
            System.out.println("✅ Table successfully saved to: " + fileName);
        } catch (IOException e) {
            System.out.println("⚠️ Error saving file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Advanced Java Table Architect ---");

        // Input validation loop
        int size = 0;
        while (size <= 0) {
            System.out.print("Enter the grid size (positive integer): ");
            if (scanner.hasNextInt()) {
                size = scanner.nextInt();
            } else {
                System.out.println("❌ Invalid input. Please enter a number.");
                scanner.next(); // Clear the invalid input
            }
        }

        // Logic execution
        MultiplicationTableApp app = new MultiplicationTableApp(size);
        String tableData = app.generateGrid();

        // Output to console
        System.out.println("\n" + tableData);

        // File saving option
        System.out.print("Would you like to save this to a file? (y/n): ");
        String choice = scanner.next().toLowerCase();
        if (choice.equals("y")) {
            app.saveToFile(tableData, "table_java.txt");
        }

        System.out.println("Goodbye!");
        scanner.close();
    }
}
