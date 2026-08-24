import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileSaves {
    private static final String FILE_NAME = "tasks.txt";

    public void saveTasks(ArrayList<Task> tasks) {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);

            for (Task task : tasks) {
                writer.write(task.toFileString() + "\n");
            }

            writer.close();

            System.out.println("Задачи сохранены в файл");
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении файла");
        }
    }

    public ArrayList<Task> loadTasks() {
        ArrayList<Task> tasks = new ArrayList<>();

        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return tasks;
            }

            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                if (!line.isEmpty()) {
                    Task task = Task.fromFileString(line);
                    tasks.add(task);
                }
            }

            scanner.close();

            System.out.println("Задачи загружены из файла");
        } catch (Exception e) {
            System.out.println("Ошибка при загрузке файла");
        }

        return tasks;
    }
}