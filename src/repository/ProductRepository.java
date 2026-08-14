package repository;

import model.Product;
import model.enums.OrderStatus;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import model.Orders;

public class ProductRepository {
    Map<String, Product> products;
    // Set<String> blockedProduct;
    Map<String, Map<String, Orders>> blockedProducts; // pid -> {oid , order}

    public ProductRepository() {
        this.products = new HashMap<>();
        this.blockedProducts = new HashMap<>();
    }

    public boolean blockInventory(Orders order) {
        if(!checkInventory(order.getPid(), order.getCount())) {
            return false;
        }
        
        blockedProducts.computeIfAbsent(order.getPid(), k -> new HashMap<String, Orders>()).putIfAbsent(order.getId(), order);
        updateInventoryAfterOrder(order.getPid(), order);
        return true;
    }


    public synchronized boolean updateOrderStatus(Orders order, OrderStatus orderStatus) {
        removeExpired();

        if(!blockedProducts.containsKey(order.getPid()) || !blockedProducts.get(order.getPid()).containsKey(order.getId())) {
            return false;
        }

        order.setOrderStatus(orderStatus);
        Product product = updateInventoryAfterOrder(order.getPid(), order);
        if(product == null) {
            return false;
        }
        blockedProducts.get(order.getPid()).remove(order.getId());
        if(blockedProducts.get(order.getPid()).isEmpty()) {
            blockedProducts.remove(order.getPid());
        }
        return true;
    }

    public synchronized void removeExpired() {
        for(String pid : blockedProducts.keySet()) {
            for(Map.Entry<String, Orders> entry : blockedProducts.get(pid).entrySet()) {
                Orders order  = entry.getValue();
                System.out.println(order.getId()+" "+order.getOrderStatus());
                if(order == null) {
                    continue;
                }

                if(order.getOrderStatus() == OrderStatus.CONFIRMED || order.getOrderStatus() == OrderStatus.CANCELLED) {
                    blockedProducts.get(pid).remove(entry.getKey());
                    continue;
                }

                if(order.getOrderStatus() == OrderStatus.BLOCKED && order.getOrderUpdatedAt().isBefore(LocalDateTime.now().minusSeconds(5))) {
                    System.out.println(blockedProducts);
                    System.out.println(order.getId()+" "+products.get(pid).getAvailableCount());
                    order.setOrderStatus(OrderStatus.CANCELLED);
                    updateInventoryAfterOrder(pid, order);
                    blockedProducts.get(pid).remove(entry.getKey());
                    continue;   
                }
            }
        }
    }
    

    public boolean checkInventory(String pid, int count) {
        if(!products.containsKey(pid)) {
            return false;
        }

        return products.get(pid).getAvailableCount() >= count;
    }


    public Product updateInventory(String pid, int count) {
        if(!products.containsKey(pid)) {
            return null;
        }

        Product currentProduct = products.get(pid);
        synchronized (this) {
            currentProduct.setCount(currentProduct.getCount()+count);
            currentProduct.setAvailableCount(currentProduct.getAvailableCount()+count);    
        }
        return currentProduct;
    }

    public Product updateInventoryAfterOrder(String pid, Orders order) {
        if(!products.containsKey(pid)) {
            return null;
        }

        Product currentProduct = products.get(pid);


        
        synchronized (this) {
            switch (order.getOrderStatus()) {
                case CREATED:
                    currentProduct.setAvailableCount(currentProduct.getAvailableCount()-order.getCount());                        
                    break;
                case CONFIRMED:
                    currentProduct.setAvailableCount(currentProduct.getAvailableCount()-order.getCount());                        
                    break;
                case CANCELLED:
                    currentProduct.setAvailableCount(currentProduct.getAvailableCount()+order.getCount());                        
                    break;
                default:
                    System.out.println("Invalid Status");
                    break;
            } 
        }
        return currentProduct;
    }

    public Integer getAvailableProductCount(String pid) {
        if(!products.containsKey(pid)) {
            return null;
        }

        return products.get(pid).getAvailableCount();
    }

    public Product getProduct(String pid) {
        if(!products.containsKey(pid)) {
            return null;
        }

        return products.get(pid);
    }

    public boolean addProduct(Product product) {
        if(products.containsKey(product.getPid())) {
            return false;
        }

        products.put(product.getPid(), product);
        return true;
    }
}
