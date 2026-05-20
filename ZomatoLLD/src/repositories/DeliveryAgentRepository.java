package repositories;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import entities.DeliveryAgent;

/*
 * Repository responsibility:
 * Stores delivery agents and exposes query methods needed by allocation.
 *
 * Concurrency:
 * ConcurrentHashMap makes individual save/find operations safe. It does not by
 * itself solve "two orders choose same rider"; that race is handled in
 * DeliveryAgentManager because allocation is a manager responsibility.
 */
public class DeliveryAgentRepository {
	private final Map<String, DeliveryAgent> deliveryAgents = new ConcurrentHashMap<>();
	
	public void save(DeliveryAgent agent) {
		deliveryAgents.put(agent.getId(), agent);
	}
	
	public Optional<DeliveryAgent> findById(String agentId) {
		return Optional.ofNullable(deliveryAgents.getOrDefault(agentId, null));
	}
	
	public List<DeliveryAgent> findAllAvailable(){
		List<DeliveryAgent> availableAgents = new ArrayList<>();
		for(DeliveryAgent agent: deliveryAgents.values()) {
			if(agent.isAvailable()) availableAgents.add(agent);
		}
		return availableAgents;
	}
	
	public void updateAvailability(String agentId, boolean available) {
		DeliveryAgent agent = deliveryAgents.get(agentId);
		if(agent!=null) {
			agent.setAvailable(available);

		}
	}
}
