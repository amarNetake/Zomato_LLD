package client;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import entities.Customer;
import entities.Location;
import entities.MenuItem;
import entities.Order;
import entities.Restaurant;
import enums.OrderStatus;
import managers.DeliveryAgentManager;
import managers.OrderManager;
import managers.RestaurantManager;
import managers.UserManager;
import notifications.CustomerNotifier;
import notifications.DeliveryAgentNotifier;
import notifications.RestaurantNotifier;
import repositories.CustomerRepository;
import repositories.DeliveryAgentRepository;
import repositories.MenuRepository;
import repositories.OrderRepository;
import repositories.RestaurantRepository;
import services.DeliveryService;
import services.NotificationService;
import services.OrderService;
import services.RestaurantService;
import services.SearchService;
import services.UserService;
import strategies.DefaultRestaurantSearchStrategy;
import strategies.DeliveryAssignmentStrategy;
import strategies.NearestAvailableAgentStrategy;
import strategies.NinetyPercentSuccessPaymentStrategy;
import strategies.PaymentStrategy;
import strategies.RestaurantSearchStrategy;

/*
* ExecutorService choice:
	 * Notifications are IO-like, bursty and independent from the main order flow.
	 * newFixedThreadPool(3) is used instead of newCachedThreadPool() because in an
	 * interview/demo system we want bounded thread growth. A real production system
	 * would use queues/Kafka/SQS and worker consumers. ExecutorService is injected
	 * into NotificationService so the service is decoupled from thread creation and
	 * tests can pass a direct/same-thread executor.*/
public class Main {
	public static void main(String[] args) {
		ExecutorService notificationExecutor = Executors.newFixedThreadPool(3);
		
		CustomerRepository customerRepository = new CustomerRepository();
        DeliveryAgentRepository deliveryAgentRepository = new DeliveryAgentRepository();
        RestaurantRepository restaurantRepository = new RestaurantRepository();
        MenuRepository menuRepository = new MenuRepository();
        OrderRepository orderRepository = new OrderRepository();
        
        UserManager userManager = new UserManager(customerRepository, deliveryAgentRepository);
        RestaurantManager restaurantManager = new RestaurantManager(restaurantRepository, menuRepository);
        DeliveryAgentManager deliveryAgentManager = new DeliveryAgentManager(deliveryAgentRepository);
        OrderManager orderManager = new OrderManager(orderRepository);
        
        NotificationService notificationService = new NotificationService(notificationExecutor);
        notificationService.addObserver(new CustomerNotifier());
        notificationService.addObserver(new RestaurantNotifier());
        notificationService.addObserver(new DeliveryAgentNotifier());
        
        RestaurantSearchStrategy searchStrategy = new DefaultRestaurantSearchStrategy();
        DeliveryAssignmentStrategy assignmentStrategy = new NearestAvailableAgentStrategy();
        PaymentStrategy paymentStrategy = new NinetyPercentSuccessPaymentStrategy();
        
        UserService userService = new UserService(userManager);
        RestaurantService restaurantService = new RestaurantService(restaurantManager);
        DeliveryService deliveryService = new DeliveryService(deliveryAgentManager, assignmentStrategy);
        OrderService orderService = new OrderService(orderManager, restaurantManager, deliveryService,
                notificationService, paymentStrategy);
        SearchService searchService = new SearchService(restaurantManager, menuRepository, searchStrategy);
        
        Customer customer = userService.registerCustomer("Amar", "Mumbai",  new Location(28.6139, 77.2090));
        userService.registerDeliveryAgent("Rider-1", new Location(28.6200, 77.2100));
        userService.registerDeliveryAgent("Rider-2", new Location(28.7000, 77.3000));
        
        Restaurant restaurant = restaurantService.onboardRestaurant("Tasty Bites", "Delhi",
                new Location(28.6150, 77.2200));
        MenuItem burger = restaurantService.addMenuItem(restaurant.getId(), "Burger", "cheese burger", 120);
        MenuItem fries = restaurantService.addMenuItem(restaurant.getId(), "Fries", "crispy potato", 80);

        List<Restaurant> results = searchService.search("Delhi", "burger", customer.getLocation(), 5);
        System.out.println("Search results: " + results);
        
        Map<String, Integer> cart = new HashMap<>();
        cart.put(burger.getId(), 2);
        cart.put(fries.getId(), 1);

        Order order = orderService.placeOrder(customer.getId(), restaurant.getId(), cart, customer.getLocation());
        System.out.println("Placed order: " + order);

        orderService.updateStatusByRestaurant(order.getId(), OrderStatus.ACCEPTED);
        orderService.updateStatusByRestaurant(order.getId(), OrderStatus.PREPARING);
        

        try {
            orderService.cancelOrder(customer.getId(), order.getId());
        } catch (RuntimeException ex) {
            System.out.println("Expected cancellation failure: " + ex.getMessage());
        }
        
        orderService.updateStatusByRestaurant(order.getId(), OrderStatus.OUT_FOR_DELIVERY);
        orderService.updateStatusByRestaurant(order.getId(), OrderStatus.DELIVERED);
        
        deliveryService.releaseDeliveryAgent(order.getDeliveryAgentId());

        System.out.println("Customer order history: " + orderService.getCustomerOrderHistory(customer.getId()));
        notificationService.shutdown();
	}
}
