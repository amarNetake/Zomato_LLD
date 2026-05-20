package entities;

import java.util.Objects;

/*
 * Menu item entity.
 *
 * Immutable because name/description/price are read frequently during
 * search and order calculation. If menu update is needed, RestaurantManager can
 * replace the item with a new object instead of mutating it, which reduces
 * concurrency bugs in in-memory maps. 
 * Also is cache-friendly, and no synchronization is needed, no locking is needed, no race condition.
 */
public class MenuItem {
	private final String id;
	private final String restaurantId;
	private final String name;
	private final String description;
	private final double price;
	public MenuItem(String id, String restaurantId, String name, String description, double price) {
		super();
		this.id = Objects.requireNonNull(id);
		this.restaurantId = Objects.requireNonNull(restaurantId);
		this.name = Objects.requireNonNull(name);
		this.description = Objects.requireNonNull(description);
		this.price = Objects.requireNonNull(price);
	}
	
	public boolean matchesKeyword(String keyword) {
		String lowerKeyword = keyword.toLowerCase();
		return this.name.toLowerCase().contains(lowerKeyword) || this.description.toLowerCase().contains(lowerKeyword);
	}

	public String getId() {
		return id;
	}

	public String getRestaurantId() {
		return restaurantId;
	}

	public String getName() {
		return name;
	}

	public String getDescription() {
		return description;
	}

	public double getPrice() {
		return price;
	}

	@Override
	public String toString() {
		return "MenuItem [id=" + id + ", restaurantId=" + restaurantId + ", name=" + name + ", description="
				+ description + ", price=" + price + "]";
	}
	
	
}
