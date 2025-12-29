package sample;

public class EventDto {
	private String accountSlug;
	private ResponseData response_data;
	public String getAccountSlug() {
		return accountSlug;
	}
	public void setAccountSlug(String accountSlug) {
		this.accountSlug = accountSlug;
	}
	public ResponseData getResponse_data() {
		return response_data;
	}
	public void setResponse_data(ResponseData response_data) {
		this.response_data = response_data;
	}
	@Override
	public String toString() {
		return "EventDto [accountSlug=" + accountSlug + ", response_data=" + response_data + ", getAccountSlug()="
				+ getAccountSlug() + ", getResponse_data()=" + getResponse_data() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	
}
