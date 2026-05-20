package states;

import enums.OrderStatus;

/*
 * State pattern interface for order life-cycle.
 *
 * Why this exists:
 * OrderManager should not contain a long if-else chain for every status
 * transition. Each concrete state class owns the valid transitions from that
 * state, so adding a new state does not require editing a central chain.
 */
public interface OrderState {
	OrderStatus getStatus();
	
	boolean canMoveTo(OrderStatus nextStatus);
	
	default boolean canCancel(OrderStatus status) {
		return canMoveTo(OrderStatus.CANCELLED);
	}
}