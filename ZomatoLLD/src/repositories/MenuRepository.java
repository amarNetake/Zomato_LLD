package repositories;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import entities.MenuItem;

/*
 * Repository responsibility:
 * Stores menu items by restaurant.
 *
 * Why separate from Restaurant:
 * Menu changes frequently, while restaurant identity is mostly stable. Keeping
 * menu in a repository lets Restaurant stay immutable and avoids mutating the
 * restaurant aggregate just to add an item.
 */
public class MenuRepository {
	private final Map<String, Map<String, MenuItem>> menuByRestaurant = new ConcurrentHashMap<>();
	
	public void save(String restaurantId, MenuItem item) {
		menuByRestaurant.computeIfAbsent(restaurantId, k->new ConcurrentHashMap<>());
		menuByRestaurant.get(restaurantId).put(item.getId(), item);
	}
	
	public Optional<MenuItem> findByRestaurantIdAndItemId(String restaurantId, String itemId) {
		return Optional.ofNullable(menuByRestaurant.containsKey(restaurantId)?
																	menuByRestaurant.get(restaurantId).getOrDefault(itemId,null):null);
	}
	
	public Collection<MenuItem> findByRestaurantId(String restaurantId){
		return menuByRestaurant.getOrDefault(restaurantId, Collections.emptyMap()).values();
	}
	
	//If that restaurant has any dish in offer that matches the keyword mentioned in search
	public boolean hasKeyword(String restaurantId, String keyword) {
		if(keyword==null || keyword.isBlank()) return true;
		for(MenuItem item: findByRestaurantId(restaurantId)) {
			if(item.matchesKeyword(keyword)) return true;
		}
		return false;
	}
}
