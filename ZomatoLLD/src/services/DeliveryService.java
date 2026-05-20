package services;

import entities.DeliveryAgent;
import entities.Location;
import entities.Restaurant;
import managers.DeliveryAgentManager;
import strategies.DeliveryAssignmentStrategy;

/*
 * Service responsibility:
 * Delivery workflow API for order service. It does not own rider availability;
 * DeliveryAgentManager does. This keeps allocation state and locking in one
 * place.
 */
public class DeliveryService {
	private final DeliveryAgentManager deliveryAgentManager;
	private final DeliveryAssignmentStrategy assignmentStrategy;
	
	public DeliveryService(DeliveryAgentManager deliveryAgentManager, DeliveryAssignmentStrategy assignmentStrategy) {
		this.deliveryAgentManager = deliveryAgentManager;
		this.assignmentStrategy = assignmentStrategy;
	}
	
	public DeliveryAgent assignDeliveryAgent(Restaurant restaurant, Location customerLocation) {
		return deliveryAgentManager.assignAgent(assignmentStrategy, restaurant, customerLocation);
	}
	
	public void releaseDeliveryAgent(String agentId) {
		deliveryAgentManager.releaseAgent(agentId);
	}
}
