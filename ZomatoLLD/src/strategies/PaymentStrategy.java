package strategies;

import entities.Order;

/*
 * Strategy pattern for payment.
 *
 * Payment provider can be replaced without touching order workflow. The service
 * only needs success/failure and applies compensating actions on failure.
 */
public interface PaymentStrategy {
	boolean pay(Order order);
}
