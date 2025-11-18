public class MailMessage {
	private String sender;
	private String recipient;
	private String subject;
	private int priority;
	
	public MailMessage() {
		
	}
	
	public MailMessage(String sender, String recipient, String subject, int priority) {
		this.sender=sender;
		this.recipient = recipient;
		this.subject=subject;
		this.priority = priority;
	}
	
	public String getSender() {
		return this.sender;
	}
	
	public void setSender(String value) {
		this.sender = value;
	}
	
	public String getRecipient() {
		return this.recipient;
	}
	
	public void setRecipient(String value) {
		this.recipient = value;
	}
	
	public String getSubject() {
		return this.subject;
	}
	
	public void setSubject(String value) {
		this.subject = value;
	}
	
	public int getPriority() {
		return this.priority;
	}
	
	public void setPriority(int value) {
		this.priority = value;
	}
	
	public void printMail() {
		System.out.println("MailMessage - From: " + this.sender + " - To: " + this.recipient + " - Subject: " + this.subject);
	}
	
}
