package repositories;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import entities.Customer;

/*
 * Repository responsibility:
 * Owns customer persistence details for this plain Java in-memory design.
 *
 * Why repository now:
 * Services and managers should not know whether customers are stored in a map,
 * database or cache. UserManager owns user life-cycle/id creation, while this
 * repository owns the storage mechanism.
 */
public class CustomerRepository {
	
	private final Map<String, Customer> customers = new ConcurrentHashMap<>();
	
	public void save(Customer customer) {
		customers.put(customer.getId(), customer);
	}
	
	public Optional<Customer> findById(String customerId) {
		return Optional.ofNullable(customers.getOrDefault(customerId, null));
	}
	
	public boolean existsById(String customerId) {
		return customers.containsKey(customerId);
	}

}
