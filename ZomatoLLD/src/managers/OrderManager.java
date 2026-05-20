package managers;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

import entities.Order;
import enums.OrderStatus;
import exceptions.FoodOrderException;
import repositories.OrderRepository;
import states.OrderState;
import states.OrderStateFactory;

/*
 * Manager responsibility:
 * Owns order status lifecycle and transition rules. Storage/history lookup is
 * delegated to OrderRepository.
 *
 * Locking:
 * Status updates and cancellation must be atomic. ReentrantLock protects the
 * status transition check and mutation together. This prevents race condition
 * where one thread starts PREPARING while another cancels a PENDING order.
 *
 * State pattern:
 * OrderManager does not own a canTransition() if-else chain. It asks the current
 * OrderState whether a transition is legal, keeping transition behavior open for
 * extension through new state classes.
 */
public class OrderManager {
	
	private final OrderRepository orderRepository;
	
	private final ReentrantLock orderLock = new ReentrantLock(true);

	public OrderManager(OrderRepository orderRepository) {
		this.orderRepository = orderRepository;
	}
	
	public Order save(Order order) {
		orderRepository.save(order);
		return order;
	}
	
	public String nextOrderId() {
		return "O-" + UUID.randomUUID().toString();
	}

	public Order getRequiredOrder(String orderId) {
		Optional<Order> order = orderRepository.findById(orderId);
		if(order.isPresent()==false) {
			throw new FoodOrderException("Order with id %s is not found".formatted(orderId));
		}
		return order.get();
	}
	
	public void updateStatus(String orderId, OrderStatus newStatus) {
		orderLock.lock();
		try {
			Order order = getRequiredOrder(orderId);
			OrderState currentState = OrderStateFactory.getState(order.getStatus());
			if(currentState.canMoveTo(newStatus) == false) {
				throw new FoodOrderException("Invalid order transition from "
                        + order.getStatus() + " to " + newStatus);
			}
			order.setStatus(newStatus);
		}
		finally {
			orderLock.unlock();
		}
	}
	
	public void cancelIfPending(String customerId, String orderId) {
		orderLock.lock();
		try {
			Order order = getRequiredOrder(orderId);
			//If order belongs to customer and if we can transition from current state to cancelled state(that is handled by me in state pattern)
			if(order.getCustomerId().equals(customerId)==false) {
				throw new FoodOrderException("Cannot cancel the order %s as it does not belong to customer %s".formatted(orderId, customerId));
			}
			OrderState currentState = OrderStateFactory.getState(order.getStatus());
			if(currentState.canMoveTo(OrderStatus.CANCELLED)==false) {
				throw new FoodOrderException("Sorry cannot cancel order now, Only PENDING orders can be cancelled");
			}
			order.setStatus(OrderStatus.CANCELLED);
		}
		finally {
			orderLock.unlock();
		}
	}

	public List<Order> getOrdersHistoryByCustomer(String customerId){
		return orderRepository.findByCustomerId(customerId).stream().collect(Collectors.toList());
	}
	
}
