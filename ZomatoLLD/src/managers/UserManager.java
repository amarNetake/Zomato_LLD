package managers;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import entities.Customer;
import entities.DeliveryAgent;
import entities.Location;
import repositories.CustomerRepository;
import repositories.DeliveryAgentRepository;

/*
 * Manager responsibility:
 * Owns user lifecycle/id creation. Storage is delegated to repositories.
 *
 * Repository pattern:
 * UserManager no longer owns maps. This keeps manager focused on lifecycle and
 * lets repositories hide in-memory/database/cache details.
 */
public class UserManager {
	private final CustomerRepository customerRepository;
	private final DeliveryAgentRepository deliveryAgentRepository;
	
	public UserManager(CustomerRepository customerRepository, DeliveryAgentRepository deliveryAgentRepository) {
		this.customerRepository = customerRepository;
		this.deliveryAgentRepository = deliveryAgentRepository;
	}
	
	public Customer createCustomer(String name, String city, Location location) {
		String customerId = "C-" + UUID.randomUUID().toString();
		
		Customer customer = new Customer(customerId, name, location, city);
		
		customerRepository.save(customer);
		return customer;
	}
	
	public DeliveryAgent createDeliveryAgent(String name, Location location) {
		String deliveryAgentId = "D-" + UUID.randomUUID().toString();
		DeliveryAgent deliveryAgent = new DeliveryAgent(deliveryAgentId, name, location);
		deliveryAgentRepository.save(deliveryAgent);
		return deliveryAgent;
	}
	
	public Customer getCustomer(String customerId) {
		return customerRepository.findById(customerId).orElse(null);
	}
	
	public DeliveryAgent getDeliveryAgent(String deliveryAgentId) {
		return deliveryAgentRepository.findById(deliveryAgentId).orElse(null);
	}
	
	public List<DeliveryAgent> getAllAvailableDeliveryAgents(){
		return deliveryAgentRepository.findAllAvailable().stream().collect(Collectors.toList());
	}
	
}
