package repositories;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import entities.Restaurant;

/*
 * Repository responsibility:
 * Stores restaurants and provides catalog lookup.
 *
 * Design choice:
 * Restaurant menu is not stored inside Restaurant anymore. Restaurant remains
 * immutable, while MenuRepository owns menu-item storage and lookup.
 */
public class RestaurantRepository {

	private final Map<String, Restaurant> restaurants = new ConcurrentHashMap<>();
	
	public void save(Restaurant restaurant) {
		restaurants.put(restaurant.getId(), restaurant);
	}
	
	public Optional<Restaurant> findById(String restaurantId) {
		return Optional.ofNullable(restaurants.getOrDefault(restaurantId, null));
	}

	public Collection<Restaurant> findAll(){
		return restaurants.values();
	}
}
