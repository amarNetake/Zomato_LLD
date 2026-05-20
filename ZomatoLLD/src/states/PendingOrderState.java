package states;

import enums.OrderStatus;

/*
 * PENDING state.
 *
 * Valid transitions:
 * - ACCEPTED: restaurant accepts the order.
 * - CANCELLED: customer cancels before preparation starts.
 * - PAYMENT_FAILED: payment failed before fulfillment starts.
 */
public class PendingOrderState implements OrderState{

	@Override
	public OrderStatus getStatus() {
		return OrderStatus.PENDING;
	}

	@Override
	public boolean canMoveTo(OrderStatus nextStatus) {
		return nextStatus == OrderStatus.ACCEPTED || nextStatus == OrderStatus.CANCELLED || nextStatus == OrderStatus.PAYMENT_FAILED;
	}

}
