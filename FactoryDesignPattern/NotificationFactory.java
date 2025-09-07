package FactoryDesignPattern;

public class NotificationFactory {

    public static Notification getNotification(String type) {
        switch(type.toUpperCase()) {
            case "EMAIL" :
            return new EmailNotification();
            case "PUSH" :
            return new PushNotification();
            case "SMS" :
            return new SMSNotification();
            default:
            throw new IllegalArgumentException("Unknown Notification Type" +type);
        }

    }

}
