package FactoryDesignPattern;

public class EmailNotification implements Notification{
   // String message;

    public void send(String message) {
        System.out.println("Sending Email" +message);

        //Integrate with JAVA Mail Sender API
    }

}
