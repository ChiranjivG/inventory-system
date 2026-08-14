package service;

import model.Orders;
import model.enums.OrderStatus;
import repository.OrderRepository;
import repository.ProductRepository;

public class OrderService {
    ProductRepository productRepository;
    OrderRepository orderRepository;

    public OrderService(ProductRepository productRepository, OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    public boolean orderProduct(Orders order) {

        if(!productRepository.checkInventory(order.getPid(), order.getCount())) {
            return false;
        }

        if(!productRepository.blockInventory(order)) {
            return false;
        }

        Orders createdOrder = orderRepository.createOrder(order);
        createdOrder.setOrderStatus(OrderStatus.BLOCKED);

        return createdOrder != null;

    }

    void confirmOrder(Orders order) {
        // orderRepository.g
        // productRepository.updateInventoryAfterOrder(order.getPid(), order);
    }

    void cancelOrder() {}

    
}
