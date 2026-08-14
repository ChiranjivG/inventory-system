package repository;

import model.Orders;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class OrderRepository {
    private Map<String, Orders> orders;

    public OrderRepository() {
        this.orders = new HashMap<>();
    }

    public Orders createOrder(Orders order) {
        if (orders.containsKey(order.getId())) {
            return null;
        }
        orders.put(order.getId(), order);

        return order;
    }

    public Orders getOrder(String orderId) {
        return orders.get(orderId);
    }

    // public void createBlockedOrder(Orders order) {
    //     if (blockedOrders.contains(order)) {
    //         return;
    //     }
    //     blockedOrders.add(order);
    // }
}