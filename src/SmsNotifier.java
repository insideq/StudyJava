public class SmsNotifier implements Notifier{
    private String phone;

    public SmsNotifier(String phone){
        this.phone = phone;
    }

    @Override
    public void send(String message) {
        System.out.printf("Отправлено SMS на %s: %s%n", phone, message);
        NotificationService.totalMessages++;
    }
}
