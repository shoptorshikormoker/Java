public class PushNotifier implements Notification{

    @Override
    public void sendNotification(String message) {
        IO.println("Push notificatin sent: "+message);
    }

    @Override
    public void checkStatus() {
        IO.println("Push notification status delivered");
    }
}
