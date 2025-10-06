package org.example;

public class NotificationFactoryDemo {

    interface Notification {
        void notifyUser();
    }


    static class EmailNotification implements Notification {
        @Override
        public void notifyUser() {
            System.out.println("Sending an Email notification...");
        }
    }


    static class SMSNotification implements Notification {
        @Override
        public void notifyUser() {
            System.out.println("Sending an SMS notification...");
        }
    }

    static class PushNotification implements Notification {
        @Override
        public void notifyUser() {
            System.out.println("Sending a Push notification...");
        }
    }

    static class NotificationFactory {

        public static Notification createNotification(String type) {
            if (type == null) {
                return null;
            }
            switch (type.toUpperCase()) {
                case "EMAIL":
                    return new EmailNotification();
                case "SMS":
                    return new SMSNotification();
                case "PUSH":
                    return new PushNotification();
                default:
                    return null;
            }
        }
    }


    public static void main(String[] args) {
        Notification email = NotificationFactory.createNotification("EMAIL");
        Notification sms = NotificationFactory.createNotification("SMS");
        Notification push = NotificationFactory.createNotification("PUSH");

        email.notifyUser();
        sms.notifyUser();
        push.notifyUser();
    }
}
