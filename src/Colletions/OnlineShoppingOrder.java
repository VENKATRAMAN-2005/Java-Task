package Colletions;

import java.util.*;

class Order {
    int orderId;
    int customerId;
    String productName;
    int productId;
    double price;
    int priority;

    Order(int orderId, int customerId, String productName,
          int productId, double price, int priority) {

        this.orderId = orderId;
        this.customerId = customerId;
        this.productName = productName;
        this.productId = productId;
        this.price = price;
        this.priority = priority;
    }

    public String toString() {

        return "Order ID: " + orderId +
               ", Customer ID: " + customerId +
               ", Product: " + productName +
               ", Product ID: " + productId +
               ", Price: " + price +
               ", Priority: " + priority;
    }
}

public class OnlineShoppingOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        Order o1 = new Order(104, 501, "Laptop", 1004, 55000, 2);
        Order o2 = new Order(102, 502, "Mobile", 1002, 25000, 1);
        Order o3 = new Order(105, 503, "Headphones", 1005, 2000, 3);
        Order o4 = new Order(101, 504, "Keyboard", 1001, 1500, 1);
        
        
        ArrayList<Order> orders = new ArrayList<>();
        orders.add(o1);
        orders.add(o2);
        orders.add(o3);
        orders.add(o4);

        System.out.println("1. ALL CUSTOMER ORDERS");
        
        for (Order o : orders) {
            System.out.println(o);
        }
        
        Deque<Order> pendingOrders = new ArrayDeque<>();

        pendingOrders.addLast(o1);
        pendingOrders.addLast(o2);
        pendingOrders.addLast(o3);

        pendingOrders.addFirst(o4);

        System.out.println("\n2. PENDING ORDERS");

        for (Order o : pendingOrders) {
            System.out.println(o);
        }

        pendingOrders.removeFirst();
        pendingOrders.removeLast();
        
        HashMap<Integer, Order> orderMap = new HashMap<>();

        for (Order o : orders) {
            orderMap.put(o.orderId, o);
        }

        System.out.println("\n3. SEARCH ORDER");

        System.out.println(orderMap.get(102));
        
        
        PriorityQueue<Order> priorityOrders = new PriorityQueue<>(
                Comparator.comparingInt(o -> o.priority)
        );

        priorityOrders.add(o1);
        priorityOrders.add(o2);
        priorityOrders.add(o3);
        priorityOrders.add(o4);

        System.out.println("\n4. PRIORITY-BASED ORDER PROCESSING");

        while (!priorityOrders.isEmpty()) {
            System.out.println(priorityOrders.poll());
        }
        
        
        HashSet<Integer> customerIds = new HashSet<>();

        for (Order o : orders) {
            customerIds.add(o.customerId);
        }

        customerIds.add(501);

        System.out.println("\n5. UNIQUE CUSTOMER IDS");

        for (Integer id : customerIds) {
            System.out.println(id);
        }
        
        Stack<Order> cancelledOrders = new Stack<>();

        cancelledOrders.push(o1);
        cancelledOrders.push(o2);
        cancelledOrders.push(o3);

        System.out.println("\n6. RECENTLY CANCELLED ORDER");

        System.out.println(cancelledOrders.peek());

        cancelledOrders.pop();
        
        TreeSet<Integer> productIds = new TreeSet<>();

        for (Order o : orders) {
            productIds.add(o.productId);
        }

        System.out.println("\n7. SORTED PRODUCT IDS");

        System.out.println(productIds);
        
        TreeMap<Integer, Order> sortedOrders = new TreeMap<>();

        for (Order o : orders) {
            sortedOrders.put(o.orderId, o);
        }

        System.out.println("\n8. ORDERS SORTED BY ORDER ID");

        for (Map.Entry<Integer, Order> entry :
                sortedOrders.entrySet()) {

            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

	}

}
