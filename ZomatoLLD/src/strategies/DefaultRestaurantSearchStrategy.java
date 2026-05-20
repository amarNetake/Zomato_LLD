package strategies;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import entities.Location;
import entities.Restaurant;
import repositories.MenuRepository;

/*
 * Simple string + distance based search.
 *
 * Edge cases:
 * - city/keyword can be null or blank, then ignored.
 * - location can be null, then proximity filter/sort is skipped.
 * - radiusKm <= 0 means no radius filter.
 */
public class DefaultRestaurantSearchStrategy implements RestaurantSearchStrategy{

	@Override
	public List<Restaurant> search(Collection<Restaurant> restaurants, String city, String keyword, Location location,
			double radiusKm, MenuRepository menuRepository) {
		return restaurants.stream()
						 .filter(restaurant -> city == null || city.isBlank()==true || restaurant.getCity().equalsIgnoreCase(city))
						 .filter(restaurant -> menuRepository.hasKeyword(restaurant.getId(), keyword))
						 .filter(restaurant -> location == null || radiusKm <= 0 || restaurant.getLocation().distanceTo(location) <= radiusKm)
						 .sorted(location==null ? Comparator.comparing(Restaurant::getName): Comparator.comparingDouble(r -> r.getLocation().distanceTo(location)))
						 .collect(Collectors.toList());
	}
	
}
