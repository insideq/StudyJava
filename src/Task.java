public class Task {
    private static int idCounter = 1;
    private final int id;
    private String description;
    private boolean isDone;

    public Task(String description) {
        this.id = idCounter;
        idCounter++;
        this.description = description;
        this.isDone = false;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isDone() {
        return isDone;
    }

    public void setDone(boolean done) {
        isDone = done;
    }
}
