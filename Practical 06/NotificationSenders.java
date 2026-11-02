public class NotificationSenders {
    @FunctionalInterface
    private interface Notifier {
        void send(String message);
    }

    private interface Urgent {}

    public static void main(String[] args) {
        Notifier email = (Notifier & Urgent) message -> System.out.println("Email: " + message);
        Notifier sms = message -> System.out.println("SMS: " + message);
        Notifier[] senders = {email, sms};
        String message = "System maintenance at 9 PM";

        for (Notifier sender : senders) {
            sender.send(message);
            if (sender instanceof Urgent) {
                sender.send("URGENT: " + message);
            }
        }
    }
}