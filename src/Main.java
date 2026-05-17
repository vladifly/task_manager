import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.InputMismatchException;
import java.util.Properties;
import java.util.Scanner;

public class Main {
    private static Path tasks = Path.of("C://Users//Vladifly//IdeaProjects//task_manager//tasks.properties");
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.printf("%n%n1. Add task%n");
            System.out.println("2. Delete task");
            System.out.println("3. Print all tasks");
            System.out.println("4. Delete all tasks");
            System.out.print(":");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Write a number!");
                scanner.nextLine();
                continue;
            }

            if (choice == 1) {
                Task.add(tasks, scanner);
            } else if (choice == 2) {
                Task.delete(tasks, scanner);
            } else if (choice == 3) {
                Task.print(tasks);
            } else if (choice == 4) {
                Task.deleteAllTasks(tasks);
            }
        }
    }
}