import java.util.concurrent.CompletableFuture;

public class MailConsumer implements Runnable {
    private final MailQueue queue;
    private boolean _running = true;

    public MailConsumer(MailQueue mq) {
        this.queue = mq;
    }

    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {}
    }

    @Override
    public void run() {
        while(_running) {
            CompletableFuture<MailMessage> futureMail = CompletableFuture.supplyAsync(() -> {
                sleep(200);
                MailMessage m = this.queue.processMail();
                if(m == null)
                    throw new RuntimeException("Mail message is null");
                else
                    return m;
            });

            futureMail.exceptionally( ex -> {
                System.err.println("Mail consumer exception: " + ex.getMessage());
                return null;
                    })
                .thenAccept(mail -> { System.out.println("The mail with title <" + mail.getSubject() + "> has been removed"); });
            sleep(200);
        }
    }
}
