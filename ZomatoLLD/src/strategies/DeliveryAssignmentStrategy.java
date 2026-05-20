package strategies;

import java.util.List;

import entities.DeliveryAgent;
import entities.Location;
import entities.Restaurant;

/*
 * Strategy pattern for delivery assignment.
 *
 * Requirement says select by combined proximity:
 * agent -> restaurant + restaurant -> customer.
 * This interface lets us replace it with batching, rating, capacity or fairness
 * based assignment later.
 */
public interface DeliveryAssignmentStrategy {
	DeliveryAgent selectAgent(List<DeliveryAgent> availableAgents, Restaurant restaurant, Location customerLocation);
}
