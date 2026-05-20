package exceptions;

//For interview time constraint I am creating a single generic exception that can occur during life-cycle of food ordering
public class FoodOrderException extends RuntimeException{

	public FoodOrderException(String message) {
		super(message);
	}
}
