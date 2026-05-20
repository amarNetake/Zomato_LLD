package notifications;


/*
 * Observer interface for notifications.
 *
 * Each implementation decides whether it is relevant for customer, restaurant
 * or delivery agent. This keeps NotificationService generic and open for
 * extension.
 */
public interface OrderObserver {
	void onOrderEvent(OrderEvent event);
}
