import java.time.Duration;
import java.time.LocalDateTime;

import model.Orders;
import model.Product;
import model.enums.OrderStatus;
import repository.OrderRepository;
import repository.ProductRepository;
import service.OrderService;
import service.ProductService;

public class Main {
    public static void main(String[] args) {
        
        Product product1 = new Product("p1", "Product1", 10, 10);
        Product product2 = new Product("p2", "Product2", 10, 10);
        Product product3 = new Product("p3", "Product3", 10, 10);
        Product product4 = new Product("p4", "Product4", 10, 10);

        ProductRepository productRepository = new ProductRepository();
        OrderRepository orderRepository = new OrderRepository();

        ProductService productService = new ProductService(productRepository);
        OrderService orderService = new OrderService(productRepository, orderRepository);
        productService.startBackgroundExpiryThread();

        // String id, String pid, String uid, int count, LocalDateTime orderCreatedAt, LocalDateTime orderUpdatedAt, OrderStatus orderStatus
        Orders order1 = new Orders("o1", "p1", "u1", 6, LocalDateTime.now(), LocalDateTime.now(), OrderStatus.CREATED);
        Orders order2 = new Orders("o2", "p1", "u1", 6, LocalDateTime.now(), LocalDateTime.now(), OrderStatus.CREATED);
        Orders order3 = new Orders("o1", "p2", "u2", 5, LocalDateTime.now(), LocalDateTime.now(), OrderStatus.CREATED);
        
        productService.addProduct(product1);
        System.out.println(productService.getInventory("p1"));
        System.out.println(orderService.orderProduct(order1));
        System.out.println(productService.getInventory("p1"));
        System.out.println(orderService.orderProduct(order2));
        System.out.println(productService.getInventory("p1"));
        try{
            Thread.sleep(Duration.ofSeconds(10));
        } catch(Exception e) {}
        System.out.println(productService.getInventory("p1"));

    }
}
