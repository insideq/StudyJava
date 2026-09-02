public class Meeting extends Event{
    private String[] participants;

    public Meeting(String name, String date, String[] participants) {
        super(name, date);
        this.participants = participants;
    }

    public String[] getParticipants() {
        return participants;
    }
}
