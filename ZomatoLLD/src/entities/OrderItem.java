package entities;

import java.util.Objects;

/*
 * Immutable snapshot of an ordered item.
 *
 * Why snapshot:
 * Menu price/name may change later. OrderItem stores item name and price at
 * order time so historical invoices remain correct.
 */
public class OrderItem {
	
	private final String menuItemId;
	private final String itemName;
	private final int quantity;
	private final double priceAtOrderTime;
	
	public OrderItem(String menuItemId, String itemName, int quantity, double priceAtOrderTime) {
		super();
		this.menuItemId = Objects.requireNonNull(menuItemId);
		this.itemName = Objects.requireNonNull(itemName);
		this.quantity = Objects.requireNonNull(quantity);
		this.priceAtOrderTime = priceAtOrderTime;
	}
	
	public double total() {
		return quantity * priceAtOrderTime;
	}
	
	public String getMenuItemId() {
		return this.menuItemId;
	}

	@Override
	public String toString() {
		return itemName + "x" + quantity;
	}

	
}
