public class Task {
    private int id;
    private String title;
    private boolean completed;

    public Task(int id, String title, boolean completed) {
        this.id = id;
        this.title = title;
        this.completed = completed;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        this.completed = true;
    }

    @Override
    public String toString() {
        String status = completed ? "[x]" : "[ ]";
        return id + ". " + status + " " + title;
    }

    public String toFileString() {
        return id + ";" + title + ";" + completed;
    }

    public static Task fromFileString(String line) {
        String[] parts = line.split(";");

        int id = Integer.parseInt(parts[0]);
        String title = parts[1];
        boolean completed = Boolean.parseBoolean(parts[2]);

        return new Task(id, title, completed);
    }
}