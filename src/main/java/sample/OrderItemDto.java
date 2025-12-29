package sample;

import java.util.Objects;

public class OrderItemDto {
	private String vendorOrderNumber;
	private String esin;
	public OrderItemDto(String vendorOrderNumber, String esin) {
		super();
		this.vendorOrderNumber = vendorOrderNumber;
		this.esin = esin;
	}
	public String getCustomerOrderNumber() {
		return vendorOrderNumber;
	}
	public void setCustomerOrderNumber(String customerOrderNumber) {
		this.vendorOrderNumber = customerOrderNumber;
	}
	public String getEsin() {
		return esin;
	}
	public void setEsin(String esin) {
		this.esin = esin;
	}
	
	@Override
	public String toString() {
		return "OrderItemDto [vendorOrderNumber=" + vendorOrderNumber + ", esin=" + esin + "]";
	}
//	@Override
//	public boolean equals(Object o) {
//		if(this == o) return true;
//		if(o == null || getClass() != o.getClass()) return false;
//		OrderItemDto that = (OrderItemDto) o;
//		return Objects.equals(vendorOrderNumber, that.vendorOrderNumber) &&
//				Objects.equals(esin, that.esin);
//	}
//	
	@Override
	public int hashCode() {
		return Objects.hash(vendorOrderNumber, esin);
	}
}
