package semester1.practice12;

import java.util.Objects;

public class EmailMessage {
    private final String id;
    private final String senderDomain;
    private final String subject;
    private final double spamScore;

    public EmailMessage(String id, String senderDomain, String subject, double spamScore) {
        this.id = id;
        this.senderDomain = senderDomain;
        this.subject = subject;
        this.spamScore = spamScore;
    }

    public String getId() {
        return id;
    }

    public String getSenderDomain() {
        return senderDomain;
    }

    public String getSubject() {
        return subject;
    }

    public double getSpamScore() {
        return spamScore;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EmailMessage other)) return false;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return id + " [" + senderDomain + "] " + subject + " (spam=" + spamScore + ")";
    }
}
