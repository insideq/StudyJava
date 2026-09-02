public class Reminder extends Event {
    private String message;

    public Reminder(String name, String date, String message) {
        super(name, date);
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
