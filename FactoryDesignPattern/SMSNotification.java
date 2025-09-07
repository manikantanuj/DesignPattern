package FactoryDesignPattern;

public class SMSNotification implements Notification {

    public void send(String message) {
        System.out.println("Sending SMS "+message);
        //Integrate with SMS API
    }
}
