package strategies;

import java.util.Comparator;
import java.util.List;

import entities.DeliveryAgent;
import entities.Location;
import entities.Restaurant;

/*
 * Assignment strategy using minimum combined distance.
 *
 * Decoupling:
 * The strategy only ranks candidates. DeliveryAgentManager owns locking and
 * marking agents busy. This separation keeps algorithm code pure and testable.
 */
public class NearestAvailableAgentStrategy implements DeliveryAssignmentStrategy{

	@Override
	public DeliveryAgent selectAgent(List<DeliveryAgent> availableAgents, Restaurant restaurant,
			Location customerLocation) {
		return availableAgents.stream()
					   .min(Comparator.comparingDouble(agent -> combinedDistance(agent, restaurant, customerLocation)))
					   .orElse(null);
	}
	
	private double combinedDistance(DeliveryAgent agent, Restaurant restaurant, Location customerLocation) {
		double agentToRestaurantDistance = agent.getLocation().distanceTo(restaurant.getLocation());
		double restaurantToCustomerDistance = restaurant.getLocation().distanceTo(customerLocation);
		double totalDistance = agentToRestaurantDistance + restaurantToCustomerDistance;
		return totalDistance;
	}
	
}
