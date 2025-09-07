package FactoryDesignPattern;

public class FactoryMain {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.notifyUser("email", "HI THERE HOW ARE YOU");
        service.notifyUser("PUSH", "TI TI TI TI");
        service.notifyUser("SMS", "HELLO SMS");
      //  service.notifyUser("TITI", "TITI ALERT");
    }

}
