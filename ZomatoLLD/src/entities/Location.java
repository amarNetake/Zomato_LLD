package entities;

public class Location {
	private final double latitude;
	private final double longitude;
	
	public Location(double latitude, double longitude) {
		this.latitude = latitude;
		this.longitude = longitude;
	}
	
	public double distanceTo(Location other) {
		double latdiff = this.latitude - other.latitude;
		double londiff = this.longitude - other.longitude;
		//1 degree of latitude is 111km on Earth
		//So to convert approximate degree distance to kilometers I multiplied it with 111.
		return Math.sqrt(latdiff * latdiff + londiff * londiff) * 111;
	}
	
	public double getLatitude() {
		return latitude;
	}

	public double getLongitude() {
		return longitude;
	}
	
}
