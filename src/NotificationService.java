public abstract class NotificationService {
    private final String serviceName;

    public static int totalMessages = 0;

    public NotificationService(String serviceName) {
        this.serviceName = serviceName;
    }
}
