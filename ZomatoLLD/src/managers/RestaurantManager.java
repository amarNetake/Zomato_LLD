package managers;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import entities.Location;
import entities.MenuItem;
import entities.Restaurant;
import exceptions.FoodOrderException;
import repositories.MenuRepository;
import repositories.RestaurantRepository;

/*
 * Manager responsibility:
 * Owns restaurant/menu lifecycle rules. Actual storage lives in repositories.
 *
 * Repository pattern:
 * RestaurantManager creates ids, validates lifecycle operations and delegates
 * persistence to RestaurantRepository/MenuRepository.
 */
public class RestaurantManager {
	
	private final RestaurantRepository restaurantRepository;
	private final MenuRepository menuRepository;
	
	public RestaurantManager(RestaurantRepository restaurantRepository, MenuRepository menuRepository) {
		this.restaurantRepository = restaurantRepository;
		this.menuRepository = menuRepository;
	}
	
	
	public Restaurant addRestaurant(String name, String city, Location location) {
		Restaurant restaurant = new Restaurant("R-" + UUID.randomUUID().toString(), name, city, location);
		restaurantRepository.save(restaurant);
		return restaurant;
	}
	
	public MenuItem addMenuItem(String restaurantId, String name, String description, double price) {
		if(price <= 0) {
			throw new FoodOrderException("Menu item price must be positive...");
		}
		if(restaurantRepository.findById(restaurantId).isPresent()==false) {
			throw new FoodOrderException("Restaurant not found with id: " + restaurantId);
		}
		MenuItem item = new MenuItem("M-" + UUID.randomUUID().toString(), restaurantId, name, description, price);
		menuRepository.save(restaurantId, item);
		return item;
	}
	
	public Restaurant getRequiredRestaurant(String restaurantId) {
		Optional<Restaurant> restaurant = restaurantRepository.findById(restaurantId);
		if(restaurant.isPresent()==false) {
			throw new FoodOrderException("Restaurant not found with id: " + restaurantId);
		}
		return restaurant.get();
	}
	
	public MenuItem getRequiredMenuItem(String restaurantId, String itemId) {
		MenuItem item = menuRepository.findByRestaurantIdAndItemId(restaurantId, itemId).orElse(null);
		if(item == null) {
			throw new FoodOrderException("No menu item found for id %s in restaurant id %s".formatted(itemId, restaurantId));
		}
		return item;
	}
	
	public List<Restaurant> getAllRestaurants(){
		return restaurantRepository.findAll().stream().collect(Collectors.toList());
	}
	
}
