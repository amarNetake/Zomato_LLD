package states;

import enums.OrderStatus;

/*
 * CANCELLED terminal state.
 *
 * Once cancelled, the food fulfillment workflow is closed. Any refund is tracked
 * using PaymentStatus, not by moving the order back to another state.
 */
public class CancelledOrderState implements OrderState{

	@Override
	public OrderStatus getStatus() {
		return OrderStatus.CANCELLED;
	}

	@Override
	public boolean canMoveTo(OrderStatus nextStatus) {
		return false;
	}

}
