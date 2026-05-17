import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Task {
    private static Properties prop = new Properties();
    public static void add(Path properties, Scanner scanner) {
        try (BufferedReader reader = Files.newBufferedReader(properties, StandardCharsets.UTF_8)) {
            prop.load(reader);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Write a task. If you want to go to the nex line enter /nl:");
        System.out.print(":");
        String text = scanner.nextLine();

        prop.setProperty(String.valueOf(prop.size()+1), text);

        try (OutputStream output = Files.newOutputStream(properties)) {
            prop.store(output, null);
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
        System.out.printf("Successfully added %n");
    }
    public static void delete(Path properties, Scanner scanner) {
        try (BufferedReader reader = Files.newBufferedReader(properties, StandardCharsets.UTF_8)) {
            prop.load(reader);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Write a number of task, which you want to remove");
        System.out.print(":");
        String number = scanner.nextLine();
        boolean isCan = true;
        int Inumber = 0;
        try {
            Inumber = Integer.parseInt(number.trim());
        } catch (NumberFormatException e) {
            System.out.println("Please write a number");
            isCan = false;
        }

        if (isCan) {
            if (!prop.containsKey(number)) {
                try {
                    List<String> keys = new ArrayList<>(prop.stringPropertyNames());
                    number = keys.get(Inumber-1);
                } catch (IndexOutOfBoundsException e) {
                    number = "nothing";
                }
            }
            prop.remove(number);
            if (!number.equals("nothing")) {
                System.out.println("Successfully");
            } else {
                System.out.println("Index not found");
            }

            try (OutputStream output = Files.newOutputStream(properties)) {
                prop.store(output, null);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void deleteAllTasks(Path properties) {
        try (BufferedReader reader = Files.newBufferedReader(properties, StandardCharsets.UTF_8)) {
            prop.load(reader);
        } catch (IOException e) {
            e.printStackTrace();
        }
        prop = new Properties();
        try (BufferedWriter writer = Files.newBufferedWriter(properties, StandardCharsets.UTF_8)) {
            prop.store(writer, null);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Successfully");
    }

    public static void print(Path properties) {
        System.out.printf("%n%n");

        try (InputStream input = Files.newInputStream(properties)) {
            prop.load(input);
        } catch (IOException e) {
            throw  new RuntimeException(e);
        }

        try (OutputStream output = Files.newOutputStream(properties)) {
            String[] lines = null;
            Iterator iterator = prop.keySet().iterator();
            int counter = 1;
            while (iterator.hasNext()) {
                String key = (String) iterator.next();
                String value = prop.getProperty(key);

                if (!(String.valueOf(counter).equals(key))) {
                    prop.remove(key);
                    prop.setProperty(String.valueOf(counter), value);
                    key = String.valueOf(counter);
                }

                System.out.println(key + ".");
                lines = value.split("/nl");
                for (int i = 0; i < lines.length; i++) {
                    if (lines[i] != null) {
                        System.out.println(lines[i]);
                    }
                }
                System.out.println();

                counter += 1;
            }
            prop.store(output, null);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println();
        Random random = new Random();
        Support support = Support.values()[random.nextInt(1, 8)];
        System.out.println(support.motivation());
    }
}
