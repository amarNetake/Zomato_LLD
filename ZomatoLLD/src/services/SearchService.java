package services;

import java.util.Collection;
import java.util.List;

import entities.Location;
import entities.Restaurant;
import managers.RestaurantManager;
import repositories.MenuRepository;
import strategies.RestaurantSearchStrategy;

/*
 * Service responsibility:
 * Search use-case orchestration. It fetches candidates from RestaurantManager
 * and delegates filtering/ranking to RestaurantSearchStrategy.
 */
public class SearchService {
	
	private final RestaurantManager restaurantManager;
	private final MenuRepository menuRepository;
	private final RestaurantSearchStrategy restaurantSearchStrategy;
	
	public SearchService(RestaurantManager restaurantManager, MenuRepository menuRepository,
			RestaurantSearchStrategy restaurantSearchStrategy) {
		this.restaurantManager = restaurantManager;
		this.menuRepository = menuRepository;
		this.restaurantSearchStrategy = restaurantSearchStrategy;
	}
	
	public List<Restaurant> search(String city, String keyword, Location location, double radiusKm){
		Collection<Restaurant> restaurants = restaurantManager.getAllRestaurants();
		return restaurantSearchStrategy.search(restaurants, city, keyword, location, radiusKm, menuRepository);
	}
	
}
