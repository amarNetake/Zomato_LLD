package strategies;

import java.util.concurrent.ThreadLocalRandom;

import entities.Order;

/*
 * Demo payment strategy with 90% success rate.
 *
 * ThreadLocalRandom is preferred over shared Random for concurrent calls because
 * it avoids contention and is simple for multi-threaded service demos.
 */
public class NinetyPercentSuccessPaymentStrategy implements PaymentStrategy{

	@Override
	public boolean pay(Order order) {
		return ThreadLocalRandom.current().nextInt(100) < 90;
	}

}
