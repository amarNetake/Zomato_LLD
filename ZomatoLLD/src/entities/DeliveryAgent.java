package entities;

/*
 * Mutable fields:
 * - availability of driver changes during assignment/completion.
 * - location changes as the rider moves.
 *
 * Concurrency note:
 * Assignment is not decided by mutating this object directly from services.
 * DeliveryAgentManager owns the lock and life-cycle so two orders cannot assign
 * the same available rider at the same time.
 * */
public class DeliveryAgent extends User{

	private boolean isAvailable;
	
	public DeliveryAgent(String id, String name, Location location) {
		super(id, name, location);
		this.isAvailable = true;
	}

	public boolean isAvailable() {
		return isAvailable;
	}

	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

	@Override
	public String toString() {
		return "DeliveryAgent-[id = %s, name = %s, availability_status = %s]".formatted(this.getId(), this.getName(), this.isAvailable());
	}
	
	
	
}
