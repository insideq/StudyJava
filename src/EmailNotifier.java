public class EmailNotifier implements Notifier{
    private String email;

    public EmailNotifier(String email){
        this.email = email;
    }

    @Override
    public void send(String message) {
        System.out.printf("Отправлено на email %s: %s%n", email, message);
        NotificationService.totalMessages++;
    }
}
