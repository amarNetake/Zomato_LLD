package services;

import entities.Customer;
import entities.DeliveryAgent;
import entities.Location;
import managers.UserManager;

/*
 * Service responsibility:
 * Registration workflow and validation. It delegates actual storage/id lifecycle
 * to UserManager. This follows the rule: Service orchestrates, Manager owns state.
 */
public class UserService {
	
	private final UserManager userManager;
	
	public UserService(UserManager userManager) {
		this.userManager = userManager;
	}
	
	public Customer registerCustomer(String name, String city, Location location) {
		validateName(name);
		return userManager.createCustomer(name, city, location);
	}
	
	public DeliveryAgent registerDeliveryAgent(String name, Location location) {
		validateName(name);
		return userManager.createDeliveryAgent(name, location);
	}
	
	private void validateName(String name) {
		if(name == null || name.isBlank()) {
			throw new IllegalArgumentException("Name cannot be blank");
		}
	}
}
