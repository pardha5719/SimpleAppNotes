import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class SimpleAppNotes {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("Welcome to Simple Notes App");

        do {
            System.out.println("\nChoose an option:");
            System.out.println("1. Write a note");
            System.out.println("2. Read notes");
            System.out.println("3. Exit");
            System.out.print("Your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1:
                        writeNote(scanner);
                        break;
                    case 2:
                        readNotes();
                        break;
                    case 3:
                        System.out.println("Exiting. Have a great day!");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            }

        } while (choice != 3);

        scanner.close();
    }

    public static void writeNote(Scanner scanner) throws IOException {
        System.out.print("Enter your note: ");
        String note = scanner.nextLine();

        FileWriter writer = new FileWriter("notes.txt", true); // append mode
        writer.write(note + "\n");
        writer.close();
        System.out.println("Note saved.");
    }

    public static void readNotes() throws IOException {
        FileReader reader = new FileReader("notes.txt");
        int character;
        System.out.println("\nYour Notes:");
        while ((character = reader.read()) != -1) {
            System.out.print((char) character);
        }
        reader.close();
    }
}