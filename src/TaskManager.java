import java.util.ArrayList;

public class TaskManager {
    private ArrayList<Task> tasks;
    private int nextId;

    public TaskManager() {
        tasks = new ArrayList<>();
        nextId = 1;
    }

    public void addTask(String title) {
        Task task = new Task(nextId, title, false);
        tasks.add(task);
        nextId++;
    }

    public void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Задач нет");
            return;
        }

        System.out.println("Список задач:");

        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    public boolean completeTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.markCompleted();
                return true;
            }
        }

        return false;
    }

    public boolean deleteTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                tasks.remove(task);
                return true;
            }
        }

        return false;
    }

    public boolean hasTasks() {
        return !tasks.isEmpty();
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }

    public void setTasks(ArrayList<Task> tasks) {
        this.tasks = tasks;

        int maxId = 0;

        for (Task task : tasks) {
            if (task.getId() > maxId) {
                maxId = task.getId();
            }
        }

        this.nextId = maxId + 1;
    }
}