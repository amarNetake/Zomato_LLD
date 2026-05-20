package repositories;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import entities.Order;

/*
 * Repository responsibility:
 * Stores orders and maintains query index by customer id.
 *
 * Why history index is here:
 * "Find orders by customer" is a persistence/query concern. OrderManager still
 * owns status life-cycle rules, but storage and lookup are delegated here.
 */
public class OrderRepository {
	private final Map<String, Order> orders = new ConcurrentHashMap<>();
	private final Map<String, List<Order>> historyByCustomer = new ConcurrentHashMap<>();
	
	public Order save(Order order) {
		orders.put(order.getId(), order);
		historyByCustomer.computeIfAbsent(order.getCustomerId(), id -> Collections.synchronizedList(new ArrayList<>()));
		historyByCustomer.get(order.getCustomerId()).add(order);
		return order;
	}
	
	public Optional<Order> findById(String orderId) {
        return Optional.ofNullable(orders.get(orderId));
    }
	
	public List<Order> findByCustomerId(String customerId){
		List<Order> history = historyByCustomer.getOrDefault(customerId, Collections.emptyList());
		//The synchronization is needed because Collections.synchronizedList(new ArrayList<>()) is only partially thread-safe.
		//Collections.synchronizedList() makes individual operations thread-safe: add(), remove(), get()
		//To avoid while thread 1 adding new order and thread 2 copying list simultaneously, causing inconsistent reads.
		//If thread1 and thread2 both attempt to modify list at the same time.
		//ConcurrentModificationException can happen if:
		// - thread1 is iterating over list of orders and at the same time thread2 adds new Order to history list of same customer
		synchronized(history) {
			return new ArrayList<>(history);
		}
	}
}
