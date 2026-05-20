package notifications;

import entities.Order;

/*
 * Immutable event passed to notification observers.
 *
 * Observer pattern decouples order workflow from notification channels. Adding
 * SMS/WhatsApp/email later should not change OrderService.
 */
public class OrderEvent {
	private final Order order;
	private final String message;
	
	public OrderEvent(Order order, String message) {
		this.order = order;
		this.message = message;
	}

	public Order getOrder() {
		return order;
	}

	public String getMessage() {
		return message;
	}
	
}
