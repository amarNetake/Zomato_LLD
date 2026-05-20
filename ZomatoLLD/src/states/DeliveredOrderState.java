package states;

import enums.OrderStatus;

/*
 * DELIVERED terminal state.
 *
 * No further transition is allowed. Refund/support workflows can be modeled as
 * separate flows instead of reopening the order lifecycle.
 */
public class DeliveredOrderState implements OrderState{

	@Override
	public OrderStatus getStatus() {
		return OrderStatus.DELIVERED;
	}

	@Override
	public boolean canMoveTo(OrderStatus nextStatus) {
		return false;
	}
	
}
