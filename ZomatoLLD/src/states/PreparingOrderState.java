package states;

import enums.OrderStatus;

/*
 * PREPARING state.
 *
 * Cancellation is blocked because the restaurant has started work. The only
 * normal forward movement is OUT_FOR_DELIVERY.
 */
public class PreparingOrderState implements OrderState{

	@Override
	public OrderStatus getStatus() {
		return OrderStatus.PREPARING;
	}

	@Override
	public boolean canMoveTo(OrderStatus nextStatus) {
		return nextStatus == OrderStatus.OUT_FOR_DELIVERY;
	}


}
