package states;

import enums.OrderStatus;

/*
 * OUT_FOR_DELIVERY state.
 *
 * Rider has picked up the order. The only successful terminal transition is
 * DELIVERED.
 */
public class OutForDeliveryOrderState implements OrderState{

	@Override
	public OrderStatus getStatus() {
		return OrderStatus.OUT_FOR_DELIVERY;
	}

	@Override
	public boolean canMoveTo(OrderStatus nextStatus) {
		return nextStatus == OrderStatus.DELIVERED;
	}
	
}
