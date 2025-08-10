import java.io.*;
import java.util.Scanner;

public class NotesApp {
    private static final String FILE_NAME = "notes.txt";
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== Notes App ===");
            System.out.println("1. Write a new note");
            System.out.println("2. View all notes");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> writeNote();
                case 2 -> readNotes();
                case 3 -> System.out.println("Exiting Notes App...");
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 3);
    }

    // Write a note to file
    private static void writeNote() {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) { // append = true
            System.out.print("Enter your note: ");
            String note = sc.nextLine();
            fw.write