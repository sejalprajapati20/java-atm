package May26;

public class NotificationMain {
    public static void main(String[] args) {
        Notification n=new Notification();

        n= new EmailNotification();
        n.send("welcome user!");

        n=new SmsNotification();
        n.send("OTP: 1234");

        n= new PushNotification();
        n.send("New offer Available!");
    }
}




