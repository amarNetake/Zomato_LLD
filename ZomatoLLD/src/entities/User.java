package entities;

import java.util.Objects;

/*
 * Kept abstract because Customer and DeliveryAgent have different behavior.
 * Common identity fields live here to avoid duplication.
 */
public abstract class User {
	private final String id;
	private final String name;
	private Location location;
	
	protected User(String id, String name, Location location) {
		this.id = Objects.requireNonNull(id);
		this.name = Objects.requireNonNull(name);
		this.location = location;
	}

	public Location getLocation() {
		return location;
	}

	public void setLocation(Location location) {
		this.location = location;
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}
	
	public void updateLocation(Location location) {
		this.location = location;
	}
}
