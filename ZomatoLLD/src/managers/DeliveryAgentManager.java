package managers;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

import entities.DeliveryAgent;
import entities.Location;
import entities.Restaurant;
import exceptions.FoodOrderException;
import repositories.DeliveryAgentRepository;
import strategies.DeliveryAssignmentStrategy;

/*
 * Manager responsibility:
 * Owns delivery-agent availability and assignment lifecycle.
 *
 * Locking:
 * Assignment is a classic race condition: two simultaneous orders can see the
 * same rider as available. A single ReentrantLock guards "choose + mark busy"
 * as one atomic critical section. We keep the lock here, not in OrderService,
 * because manager owns resource coordination.
 */
public class DeliveryAgentManager {
	private final DeliveryAgentRepository deliveryAgentRepository;
	private final ReentrantLock assignmentLock = new ReentrantLock(true);
	
	public DeliveryAgentManager(DeliveryAgentRepository deliveryAgentRepository) {
		this.deliveryAgentRepository = deliveryAgentRepository;
	}
	
	public void addAgent(DeliveryAgent agent) {
		deliveryAgentRepository.save(agent);
	}
	
	public DeliveryAgent assignAgent(DeliveryAssignmentStrategy strategy,
									 Restaurant restaurant,
									 Location location) {
		assignmentLock.lock();
		try {
			List<DeliveryAgent> availableAgents = deliveryAgentRepository.findAllAvailable();
			if(availableAgents == null || availableAgents.isEmpty()) {
				throw new FoodOrderException("Sorry, no delivery agent currently available, we will assign agent as soon as one is available");
			}
			DeliveryAgent selected = strategy.selectAgent(availableAgents, restaurant, location);
			if(selected == null) {
				throw new FoodOrderException("Sorry, no delivery agent currently available, we will assign agent as soon as one is available");
			}
			else {
				deliveryAgentRepository.updateAvailability(selected.getId(), false);
				return selected;
			}
			
		}
		finally {
			assignmentLock.unlock();
		}
	}
	
	public void releaseAgent(String agentId) {
		deliveryAgentRepository.updateAvailability(agentId, true);
	}
}
