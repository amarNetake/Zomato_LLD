package states;

import enums.OrderStatus;

/*
 * PAYMENT_FAILED terminal state.
 *
 * The order should not enter restaurant preparation or delivery when payment
 * was not captured. Customer can retry by placing a new order.
 */
public class PaymentFailedOrderState implements OrderState{

	@Override
	public OrderStatus getStatus() {
		return OrderStatus.PAYMENT_FAILED;
	}

	@Override
	public boolean canMoveTo(OrderStatus nextStatus) {
		return false;
	}
	
}
