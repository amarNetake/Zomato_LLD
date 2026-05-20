package services;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

import notifications.OrderEvent;
import notifications.OrderObserver;

/*
 * Notification service using Observer pattern.
 *
 * ExecutorService:
 * Passed through constructor for dependency injection. This keeps the service
 * decoupled from threading policy, makes tests easier, and lets application
 * decide fixed/cached/single executor based on workload.
 *
 * CopyOnWriteArrayList:
 * Observer list is read far more than modified. It avoids ConcurrentModification
 * issues if a new observer is registered while notifications are being sent.
 */
public class NotificationService {
	
	private final CopyOnWriteArrayList<OrderObserver> observers = new CopyOnWriteArrayList<>(); 
	private final ExecutorService executorService;
	
	public NotificationService(ExecutorService executorService) {
		this.executorService = executorService;
	}
	
	public void addObserver(OrderObserver observer) {
		observers.addIfAbsent(observer); //addIfAbsent() is present in CopyOnWriteArrayList explicitly and not in List interface, thus I created it of concrete type only
	}
	
	public void notifyAll(OrderEvent event) {
		for(OrderObserver observer: observers) {
			executorService.submit(() -> observer.onOrderEvent(event));
		}
	}
	
	public void shutdown() {
		executorService.shutdown();
	}
}
