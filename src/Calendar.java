public class Calendar {
    Event[] events = new Event[10];
    public static Event[] getEventsForDate(Event[] events, String date){
        int count = 0;
        for (Event event : events){
            if (event != null && event.isOnDate(date)){
                count++;
            }
        }

        Event[] dateEvents = new Event[count];
        int index = 0;
        for (Event event : events){
            if (event != null && event.isOnDate(date)){
                dateEvents[index++] = event;
            }
        }
        return dateEvents;
    }
}
