package notifications;

public class DeliveryAgentNotifier implements OrderObserver{

	@Override
	public void onOrderEvent(OrderEvent event) {
		System.out.println("[Delivery Agent notification]: DeliveryAgent_ID=%s , message=%s".formatted(event.getOrder().getDeliveryAgentId(), event.getMessage()));
		
	}

}
