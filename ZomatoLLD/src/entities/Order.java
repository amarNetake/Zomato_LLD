package entities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import enums.OrderStatus;
import enums.PaymentStatus;

/*
 *
 * Mutable because order-status, payment status and assigned rider evolve over time.
 * State mutation is intentionally package/public-method controlled through
 * OrderManager/OrderService, not random callers. Order items are exposed as an
 * unmodifiable list to prevent external mutation after placement.
 */
public class Order {
	private final String id;
	private final String customerId;
	private final String restaurantId;
	private final Location deliveryLocation;
	private final List<OrderItem> items;
	private final double amount;
	
	//Mutable fields
	private OrderStatus status = OrderStatus.PENDING;
	private PaymentStatus paymentStatus = PaymentStatus.PENDING;
	private String deliveryAgentId;
	
	public Order(String id, String customerId, String restaurantId, Location deliveryLocation, List<OrderItem> items) {
		super();
		this.id = id;
		this.customerId = customerId;
		this.restaurantId = restaurantId;
		this.deliveryLocation = deliveryLocation;
		this.items = Collections.unmodifiableList(new ArrayList<>(items));
		this.amount = items.stream().map(OrderItem::total).mapToDouble(Double::doubleValue).sum();
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	public PaymentStatus getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(PaymentStatus paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public String getDeliveryAgentId() {
		return deliveryAgentId;
	}

	public void setDeliveryAgentId(String deliveryAgentId) {
		this.deliveryAgentId = deliveryAgentId;
	}

	public String getId() {
		return id;
	}

	public String getCustomerId() {
		return customerId;
	}

	public String getRestaurantId() {
		return restaurantId;
	}

	public Location getDeliveryLocation() {
		return deliveryLocation;
	}

	public List<OrderItem> getItems() {
		return items;
	}

	public double getAmount() {
		return amount;
	}

	@Override
	public String toString() {
		return "Order [id=" + id + ", amount=" + amount + ", status=" + status + ", deliveryAgentId=" + deliveryAgentId
				+ "]";
	}

	
	
	
}
