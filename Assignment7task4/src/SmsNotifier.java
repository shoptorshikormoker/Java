public class SmsNotifier implements Notification{

    @Override
    public void sendNotification(String message) {
        IO.println("Sms sent: "+message);
    }

    @Override
    public void checkStatus() {
        IO.println("Sms status delivered.");
    }
}
