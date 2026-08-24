import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        TaskManager taskService = new TaskManager();
        FileSaves fileStorage = new FileSaves();

        ArrayList<Task> loadedTasks = fileStorage.loadTasks();
        taskService.setTasks(loadedTasks);

        while (true) {
            System.out.println();
            System.out.println("Task Manager");
            System.out.println("1. Создать задачу");
            System.out.println("2. Посмотреть список задач");
            System.out.println("3. Отметить задачу выполненной");
            System.out.println("4. Удалить задачу");
            System.out.println("5. Сохранить задачи в файл");
            System.out.println("6. Выйти");
            System.out.print("Выберите пункт: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Введите название задачи: ");
                String title = scanner.nextLine();

                taskService.addTask(title);

                System.out.println("Задача создана");
            }

            else if (choice == 2) {
                taskService.showTasks();
            }

            else if (choice == 3) {
                if (!taskService.hasTasks()) {
                    System.out.println("Задач нет");
                } else {
                    taskService.showTasks();

                    System.out.print("Введите номер задачи: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    boolean success = taskService.completeTask(id);

                    if (success) {
                        System.out.println("Задача отмечена выполненной");
                    } else {
                        System.out.println("Задачи с таким номером нет");
                    }
                }
            }

            else if (choice == 4) {
                if (!taskService.hasTasks()) {
                    System.out.println("Задач нет");
                } else {
                    taskService.showTasks();

                    System.out.print("Введите номер задачи: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    boolean success = taskService.deleteTask(id);

                    if (success) {
                        System.out.println("Задача удалена");
                    } else {
                        System.out.println("Задачи с таким номером нет");
                    }
                }
            }

            else if (choice == 5) {
                fileStorage.saveTasks(taskService.getTasks());
            }

            else if (choice == 6) {
                fileStorage.saveTasks(taskService.getTasks());
                System.out.println("Выход из программы");
                break;
            }

            else {
                System.out.println("Нет такого пункта");
            }
        }

        scanner.close();
    }
}