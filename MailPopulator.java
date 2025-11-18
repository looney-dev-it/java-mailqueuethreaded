import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class MailPopulator implements Runnable {
    private MailQueue mailqueue;
    private boolean _running = true;

    List<String> emails = Arrays.asList(
            "alex.smith123@example.com",
            "jane_doe89@testmail.org",
            "random.user77@fakemail.net",
            "charlie2025@mockmail.com",
            "lucy.lane55@sample.org",
            "demo.account42@fake.net",
            "johnny_test88@trialmail.com",
            "emma.green33@dummy.org",
            "fake.user101@nomail.net",
            "sample.person77@placeholder.com"
    );

    List<String> subjects = Arrays.asList(
            "Artificial Intelligence and Ethics",
            "Climate Change and Renewable Energy",
            "History of Ancient Civilizations",
            "Modern Web Development with Laravel",
            "Psychology of Human Behavior",
            "Space Exploration and Colonization",
            "Economics of Globalization",
            "Philosophy of Technology",
            "Gardening Mediterranean Plants",
            "Literature of the 20th Century"
    );

    public MailPopulator(MailQueue mq) {
        this.mailqueue = mq;
    }

    private MailMessage generateRandomMessage() {
        MailMessage m = new MailMessage();
        Random mrand = new Random();
        m.setPriority(mrand.nextInt(10)+1);
        m.setSender(this.emails.get(mrand.nextInt(emails.size())));
        m.setSubject(this.subjects.get(mrand.nextInt(subjects.size())));
        return m;
    }

    private void stopThread() {
        this._running = false;
    }

    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {}
    }

    @Override
    public void run() {
        while(_running) {
            MailMessage m = this.generateRandomMessage();
            this.mailqueue.addMailtoQueue(m);
            sleep(400);
        }
    }
}
