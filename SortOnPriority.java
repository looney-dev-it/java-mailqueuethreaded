import java.util.Comparator;


public class SortOnPriority implements Comparator<MailMessage>{

	@Override
	public int compare(MailMessage o1, MailMessage o2) {
		return Integer.compare(o1.getPriority(), o2.getPriority());
	}
	
}
