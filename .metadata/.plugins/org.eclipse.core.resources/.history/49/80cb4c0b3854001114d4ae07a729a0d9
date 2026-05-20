package services;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import entities.DeliveryAgent;
import entities.Location;
import entities.MenuItem;
import entities.Order;
import entities.OrderItem;
import entities.Restaurant;
import enums.OrderStatus;
import enums.PaymentStatus;
import exceptions.FoodOrderException;
import managers.OrderManager;
import managers.RestaurantManager;
import notifications.OrderEvent;
import strategies.PaymentStrategy;

/*
 * Service responsibility:
 * Full order placement workflow:
 * 1. Validate restaurant/items.
 * 2. Create order snapshot.
 * 3. Process payment.
 * 4. Assign delivery agent.
 * 5. Save order and notify parties.
 *
 * Compensating transaction:
 * If payment fails, the order is marked PAYMENT_FAILED and saved for audit/history.
 * If rider assignment fails after successful payment, we refund/mark payment
 * REFUNDED and mark order CANCELLED. This is a compensating transaction because
 * payment gateway success cannot be "un-called"; we perform a logical reversal.
 *
 * Decoupling:
 * OrderService does not know payment provider internals, delivery selection
 * algorithm, notification channel details, or restaurant storage mechanics.
 */
public class OrderService {
	private final OrderManager orderManager;
	private final RestaurantManager restaurantManager;
	private final DeliveryService deliveryService;
	private final NotificationService notificationService;
	private final PaymentStrategy paymentStrategy;
	
	public OrderService(OrderManager orderManager, RestaurantManager restaurantManager, DeliveryService deliveryService,
			NotificationService notificationService, PaymentStrategy paymentStrategy) {
		this.orderManager = orderManager;
		this.restaurantManager = restaurantManager;
		this.deliveryService = deliveryService;
		this.notificationService = notificationService;
		this.paymentStrategy = paymentStrategy;
	}
	
	public Order placeOrder(String customerId, String restaurantId, Map<String, Integer> itemQuantities, Location deliveryLocation) {
		Restaurant restaurant = restaurantManager.getRequiredRestaurant(restaurantId);
		List<OrderItem> orderItems = buildOrderItems(restaurant, itemQuantities);
		Order order = new Order(orderManager.nextOrderId(), customerId, restaurantId, deliveryLocation, orderItems);
		if(!paymentStrategy.pay(order)) {
			order.setPaymentStatus(PaymentStatus.FAILED);
			order.setStatus(OrderStatus.PAYMENT_FAILED);
			orderManager.save(order);
			notificationService.notifyAll(new OrderEvent(order, "Payment failed. Order was not placed"));
			return order;
		}
		order.setPaymentStatus(PaymentStatus.SUCCESS);
		try {
			DeliveryAgent agent = deliveryService.assignDeliveryAgent(restaurant, deliveryLocation);
			order.setDeliveryAgentId(agent.getId());
			orderManager.save(order);
			notificationService.notifyAll(new OrderEvent(order, "New order placed and delivery partner assigned"));
			return order;
		}
		catch(RuntimeException ex) {
			order.setPaymentStatus(PaymentStatus.REFUNDED);
			order.setStatus(OrderStatus.CANCELLED);
			orderManager.save(order);
			notificationService.notifyAll(new OrderEvent(order, "Order cancelled because failed to assign delivery agent. Payment Refunded..."));
			throw ex;
		}
	}
	
	public void updateStatusByRestaurant(String orderId, OrderStatus newStatus) {
		orderManager.updateStatus(orderId, newStatus);
		Order order = orderManager.getRequiredOrder(orderId);
		if(newStatus == OrderStatus.DELIVERED && order.getDeliveryAgentId() != null) {
			deliveryService.releaseDeliveryAgent(order.getDeliveryAgentId());
		}
		notificationService.notifyAll(new OrderEvent(order, "Order status changed to " + newStatus));
	}
	
	public void cancelOrder(String customerId, String orderId) {
		orderManager.cancelIfPending(customerId, orderId);
		Order order = orderManager.getRequiredOrder(orderId);
		if(order.getPaymentStatus()==PaymentStatus.SUCCESS) {
			order.setPaymentStatus(PaymentStatus.REFUNDED);
		}
		if(order.getDeliveryAgentId() != null) {
			deliveryService.releaseDeliveryAgent(order.getDeliveryAgentId());
		}
		notificationService.notifyAll(new OrderEvent(order, "Order cancelled by customer..."));
	}
	
	public List<Order> getCustomerOrderHistory(String customerId){
		return orderManager.getOrdersHistoryByCustomer(customerId);
	}
	
	private List<OrderItem> buildOrderItems(Restaurant restaurant, Map<String, Integer> itemQuantities){
		if(itemQuantities == null || itemQuantities.isEmpty()) {
			throw new FoodOrderException("Order must contain atleast one item");
		}
		List<OrderItem> items = new ArrayList<>();
		for(Map.Entry<String, Integer> entry: itemQuantities.entrySet()) {
			if(entry.getValue()==null || entry.getValue() <= 0) {
				throw new FoodOrderException("Quantity must be positive for each item: " + entry.getKey());
			}
			MenuItem menuItem = restaurantManager.getRequiredMenuItem(restaurant.getId(), entry.getKey());
			items.add(new OrderItem(menuItem.getId(), menuItem.getName(), entry.getValue(), menuItem.getPrice()));
		}
		return items;
	}
}
