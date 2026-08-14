package service;

import model.Product;
import repository.ProductRepository;


public class ProductService {
    ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public int getInventory(String pid) {
        return productRepository.getAvailableProductCount(pid);
    }

    public boolean addProduct(Product product) {
        return productRepository.addProduct(product);
    }

    public Product updateInventory(String pid, int count) {
        return productRepository.updateInventory(pid, count);
    }

    public void startBackgroundExpiryThread() {
        Thread t = new Thread(() -> {
            while (true) {
                try {
                    System.out.println("Updating blocked products");
                    productRepository.removeExpired();
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });
        t.setDaemon(true);
        t.start();
    }

}
