package strategies;

import java.util.Collection;
import java.util.List;

import entities.Location;
import entities.Restaurant;
import repositories.MenuRepository;

/*
 * Strategy pattern for search.
 *
 * Search can later change to ElasticSearch, tries, geo-index etc. SearchService
 * depends on this interface, not a concrete algorithm, so business code remains
 * stable.
 */
public interface RestaurantSearchStrategy {
	
	List<Restaurant> search(Collection<Restaurant> restaurants, 
										String city, 
										String keyword, 
										Location location, 
										double radiusKm, 
										MenuRepository menuRepository);
}