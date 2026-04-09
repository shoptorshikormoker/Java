public class EmailNotifier implements Notification{
    @Override
    public void sendNotification(String message) {
        IO.println("Email sent: "+ message);
    }

    @Override
    public void checkStatus() {
        IO.println("Email status: delivered");
    }
}
