package notifications;

/*
 * Restaurant notification channel.
 *
 * Restaurant must be notified for new orders and status updates. Keeping it as
 * a separate observer avoids hardcoded notification branches in OrderService.
 */
public class RestaurantNotifier implements OrderObserver{

	@Override
	public void onOrderEvent(OrderEvent event) {
		System.out.println("[Restaurant notification]: Restaurant_ID=%s , message=%s".formatted(event.getOrder().getRestaurantId(), event.getMessage()));
		
	}

}
