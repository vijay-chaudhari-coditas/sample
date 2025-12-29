package sample;


public class StatusLog {
	private String delivered;

	public String getDelivered() {
		return delivered;
	}

	public void setDelivered(String delivered) {
		this.delivered = delivered;
	}

	@Override
	public String toString() {
		return "StatusLog [delivered=" + delivered + "]";
	}
}
