/*. Notification System – Interface
Create an interface Notifier with methods sendNotification(String message) and checkStatus(). Create classes EmailNotifier, SmsNotifier, and PushNotifier implementing the interface.*/
void main() {
    Notification email = new EmailNotifier();
    Notification sms = new SmsNotifier();
    Notification push = new PushNotifier();

    IO.println("Email notification: ");
    email.sendNotification("welcome to Java");
   email.checkStatus();

    IO.println("Sma notification:  ");
    sms.sendNotification("Hi.How are you?");
    sms.checkStatus();

    IO.println("Push notification ");
    push.sendNotification("You have new sms");
    push.checkStatus();
}
