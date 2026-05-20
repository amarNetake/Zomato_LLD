package notifications;

public class CustomerNotifier implements OrderObserver{

	@Override
	public void onOrderEvent(OrderEvent event) {
		System.out.println("[Customer notification]: Customer_ID=%s , message=%s".formatted(event.getOrder().getCustomerId(), event.getMessage()));
		
	}

}
