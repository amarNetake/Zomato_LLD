package entities;

import java.util.Objects;

/*
 * Restaurant aggregate.
 *
 * Restaurant is immutable in this repository-oriented version. Menu changes are
 * stored in MenuRepository because menu is a frequently changing child resource,
 * while restaurant identity/location are generally stable(it's name, location, city, id wont' change usually). 
 * If change is needed client can create a fresh separate object and update it in repository.
 * This keeps entity mutation low and makes repository responsibilities clearer.
 */
public class Restaurant {
	private final String id;
	private final String name;
	private final String city;
	private final Location location;
	
	public Restaurant(String id, String name, String city, Location location) {
		this.id = Objects.requireNonNull(id);
		this.name = Objects.requireNonNull(name);
		this.city = Objects.requireNonNull(city);
		this.location = Objects.requireNonNull(location);
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getCity() {
		return city;
	}

	public Location getLocation() {
		return location;
	}

	@Override
	public String toString() {
		return "Restaurant [id=" + id + ", name=" + name + ", city=" + city + "]";
	}
	
}
