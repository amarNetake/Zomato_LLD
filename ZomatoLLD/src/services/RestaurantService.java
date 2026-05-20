package services;

import entities.Location;
import entities.MenuItem;
import entities.Restaurant;
import managers.RestaurantManager;

/*
 * Service responsibility:
 * Restaurant onboarding/menu workflow and validations. RestaurantManager owns
 * restaurant/menu state; this service coordinates use cases.
 */
public class RestaurantService {
	private final RestaurantManager restaurantManager;

	public RestaurantService(RestaurantManager restaurantManager) {
		this.restaurantManager = restaurantManager;
	}
	
	public Restaurant onboardRestaurant(String name, String city, Location location) {
		if(name==null || name.isBlank() || city == null || city.isBlank()) {
			throw new IllegalArgumentException("Restaurant and City names are required");
		}
		return restaurantManager.addRestaurant(name, city, location);
	}
	
	public MenuItem addMenuItem(String restaurantId, String name, String description, double price) {
		if(name == null || name.isBlank()) {
			throw new IllegalArgumentException("Menu item name is required");
		}
		else if(price <= 0) {
			throw new IllegalArgumentException("Price must be positive value");
		}
		return restaurantManager.addMenuItem(restaurantId, name, description==null?"":description, price);
	}
	
}
