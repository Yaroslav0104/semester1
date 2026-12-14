package semester1.practice10;

class NotificationSender {
    private final String recipient;

    public NotificationSender(String recipient) { this.recipient = recipient; }
    public String getRecipient() { return recipient; }

    public String send(String message) {
        return "To " + recipient + ": " + message;
    }
}
class EmailSender extends NotificationSender {
    public EmailSender(String recipient) { super(recipient); }

    @Override
    public String send(String message) {
        return "[EMAIL -> " + getRecipient() + "] Subject: SYSTEM ALERT | Body: " + message;
    }
}

class SmsSender extends NotificationSender {
    public SmsSender(String recipient) { super(recipient); }

    @Override
    public String send(String message) {
        String trimmed = message.length() > 70 ? message.substring(0, 67) + "..." : message;
        return "[SMS -> " + getRecipient() + "] " + trimmed;
    }
}

class TelegramBotSender extends NotificationSender {
    public TelegramBotSender(String recipient) { super(recipient); }

    @Override
    public String send(String message) {
        return "[TG -> " + getRecipient() + "] **ALERT**: _" + message + "_";
    }
}