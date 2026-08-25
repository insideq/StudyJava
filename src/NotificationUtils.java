public class NotificationUtils {
    public static void sendAll(Notifier[] notifiers, String message){
        for (Notifier notifier : notifiers){
            notifier.send(message);
        }
    }
}
