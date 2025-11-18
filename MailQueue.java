import java.util.PriorityQueue;

public class MailQueue {
	private final PriorityQueue<MailMessage> priorityQueue = new PriorityQueue<MailMessage>(10, new SortOnPriority());

    //fake counter to generate an error in process mail
    private int fake_counter = 0;
	
	public void addMailtoQueue(MailMessage mail) {
		synchronized (this.priorityQueue) {
            this.priorityQueue.add(mail);
            this.priorityQueue.notify();
        }
	}

    public int queueSize() {
        synchronized (this.priorityQueue) {
            return this.priorityQueue.size();
        }
    }

	public void displayQueue() {
		for(MailMessage m:priorityQueue) {
			m.printMail();
		}
	}
	
	public MailMessage processMail() {
        synchronized(this.priorityQueue) {
            MailMessage m;

            this.fake_counter+= 1;
            if(this.fake_counter == 10) {
                this.fake_counter = 0;
                m = null;
            } else {
                m = this.priorityQueue.poll();
            }
            this.priorityQueue.notify();
            return m;
        }
	}
	
	public boolean Empty() {
		return this.priorityQueue.isEmpty();
	}
	
	public MailMessage showNext() {
		MailMessage m = this.priorityQueue.element();
		if(m!=null){
			m.printMail();
		}
		return m;
	}
}
