package FactoryDesignPattern;

public class NotificationService {

    public void notifyUser(String type, String message) {
        Notification notification = NotificationFactory.getNotification(type);
        notification.send(message);
    }

}
