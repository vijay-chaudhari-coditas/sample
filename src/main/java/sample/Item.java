package sample;

public class Item {
	private float invoiceTotal;
	private int quantity;
	public float getInvoiceTotal() {
		return invoiceTotal;
	}
	public void setInvoiceTotal(float invoiceTotal) {
		this.invoiceTotal = invoiceTotal;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	@Override
	public String toString() {
		return "Item [invoiceTotal=" + invoiceTotal + ", quantity=" + quantity + "]";
	}
}
