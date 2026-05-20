package entities;

import java.util.Objects;

public class Customer extends User{
	private final String city;
	
	public Customer(String id, String name, Location location, String city) {
		super(id, name, location);
		this.city = Objects.requireNonNull(city);
	}
	
	public String getCity() {
		return this.city;
	}

}
