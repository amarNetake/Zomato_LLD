package states;

import java.util.EnumMap;
import java.util.Map;

import enums.OrderStatus;
import exceptions.FoodOrderException;

/*
 * Factory/registry for order states.
 *
 * Why registry instead of if-else chain:
 * OrderManager asks this factory for the object matching current OrderStatus.
 * Transition rules live in concrete state classes. Adding a new state mainly
 * means creating a new state class and registering it here.
 *
 * Stateless state objects:
 * These classes contain only transition rules, no order-specific fields. One
 * shared instance per status is enough and thread-safe.
 */
public class OrderStateFactory {
	private static final Map<OrderStatus, OrderState> STATES = new EnumMap<>(OrderStatus.class);
	
	static {
		register(new PendingOrderState());
		register(new AcceptedOrderState());
		register(new PreparingOrderState());
		register(new OutForDeliveryOrderState());
		register(new DeliveredOrderState());
		register(new CancelledOrderState());
		register(new PaymentFailedOrderState());
	}
	
	private OrderStateFactory() {
		
	}
	
	public static OrderState getState(OrderStatus status) {
		OrderState state = STATES.get(status);
		if(state == null) {
			throw new FoodOrderException("No state registered for status: "+status);
		}
		return state;
	}

	public static void register(OrderState state) {
		STATES.put(state.getStatus(), state);
	}
}
