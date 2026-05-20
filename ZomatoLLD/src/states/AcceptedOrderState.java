package states;

import enums.OrderStatus;

public class AcceptedOrderState implements OrderState{

	@Override
	public OrderStatus getStatus() {
		return OrderStatus.ACCEPTED;
	}

	@Override
	public boolean canMoveTo(OrderStatus nextStatus) {
		return nextStatus == OrderStatus.PREPARING;
	}
	

}
