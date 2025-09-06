import java.time.LocalDateTime;
import java.io.File;
import java.io.IOException;

public class Task {

    private int id;
    private String title;
    private String description;
    private LocalDateTime date;
    private String status;
    private static int nextId = 1;
    private static final File file = new File("tasks.txt");

    public Task(String title, String description, String status) {
        this.id = nextId++;
        this.title = title;
        this.description = description;
        this.date = LocalDateTime.now();
        this.status = status;
    }

    // getters
    public int getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }

    public LocalDateTime getDate() {
        return this.date;
    }

    public String getStatus() {
        return this.status;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void saveTask() {
        try {

            java.io.FileWriter writer = new java.io.FileWriter(file, true);
            writer.write(id + "," + title + "," + description + "," + date + "," +
                    status + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("An error occurred while saving the task.");
            e.printStackTrace();
        }
    }
}
