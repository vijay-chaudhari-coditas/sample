package sample;

import java.util.List;

public class ResponseData {
	private String vendorOrderNumber;
	private String externalChannelID;
	private String isCOD;
	private String warehouse_id;
	private StatusLog status_log;
	private String trackingID;
	private boolean thirdPartyShipping;
	private List<Item> items;
	
	public String getIsCOD() {
		return isCOD;
	}
	public void setIsCOD(String isCOD) {
		this.isCOD = isCOD;
	}
	public boolean isThirdPartyShipping() {
		return thirdPartyShipping;
	}
	public void setThirdPartyShipping(boolean thirdPartyShipping) {
		this.thirdPartyShipping = thirdPartyShipping;
	}
	public String getVendorOrderNumber() {
		return vendorOrderNumber;
	}
	public void setVendorOrderNumber(String vendorOrderNumber) {
		this.vendorOrderNumber = vendorOrderNumber;
	}
	public String getExternalChannelID() {
		return externalChannelID;
	}
	public void setExternalChannelID(String externalChannelID) {
		this.externalChannelID = externalChannelID;
	}
	public String getWarehouse_id() {
		return warehouse_id;
	}
	public void setWarehouse_id(String warehouse_id) {
		this.warehouse_id = warehouse_id;
	}
	public String getTrackingID() {
		return trackingID;
	}
	public void setTrackingID(String trackingID) {
		this.trackingID = trackingID;
	}
	public List<Item> getItems() {
		return items;
	}
	public void setItems(List<Item> items) {
		this.items = items;
	}
	public StatusLog getStatus_log() {
		return status_log;
	}
	public void setStatus_log(StatusLog status_log) {
		this.status_log = status_log;
	}
	@Override
	public String toString() {
		return "ResponseData [vendorOrderNumber=" + vendorOrderNumber + ", externalChannelID=" + externalChannelID
				+ ", isCOD=" + isCOD + ", warehouse_id=" + warehouse_id + ", status_log=" + status_log + ", trackingID="
				+ trackingID + ", thirdPartyShipping=" + thirdPartyShipping + ", items=" + items + "]";
	}

}
