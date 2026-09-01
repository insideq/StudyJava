public final class Note {
    private final long id;
    private String title;
    private String content;
    private static long countNotes = 0;

    public Note(String title, String content) {
        id = countNotes++;
        this.title = title;
        this.content = content;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }
}
