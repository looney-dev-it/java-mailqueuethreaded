public class MailProcessor {

	public static void main(String[] args) {
        MailQueue mq = new MailQueue();

        Thread populator1 = new Thread(new MailPopulator(mq));
        Thread populator2 = new Thread(new MailPopulator(mq));

        populator1.start();
        populator2.start();

        System.out.println("Waiting that queue starts to be filled in ...");
        try {
            Thread.sleep(1000);
        }  catch (InterruptedException e) {}

        Thread consumer1 = new Thread(new MailConsumer(mq));
        consumer1.start();


        // Dummy loop to observe the behave to the logic ...
        for(int i=0; i<=20; i++) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {}
            System.out.println("Queue status : " + mq.queueSize());
        }

    }
}
