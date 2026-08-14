package model;

import model.enums.OrderStatus;

import java.time.LocalDateTime;

public class Orders {
    private String id;
    private String pid;
    private String uid;
    private int count;
    private LocalDateTime orderCreatedAt;
    private LocalDateTime orderUpdatedAt;
    private OrderStatus orderStatus;

    public Orders(String id, String pid, String uid, int count, LocalDateTime orderCreatedAt, LocalDateTime orderUpdatedAt, OrderStatus orderStatus) {
        this.id = id;
        this.pid = pid;
        this.uid = uid;
        this.count = count;
        this.orderCreatedAt = orderCreatedAt;
        this.orderUpdatedAt = orderUpdatedAt;
        this.orderStatus = orderStatus;
    }
    // getters and setters
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getPid() {
        return pid;
    }
    public void setPid(String pid) {
        this.pid = pid;
    }
    public int getCount() {
        return count;
    }
    public void setCount(int count) {
        this.count = count;
    }
    public String getUid() {
        return uid;
    }
    public void setUid(String uid) {
        this.uid = uid;
    }
    public LocalDateTime getOrderCreatedAt() {
        return orderCreatedAt;
    }
    public void setOrderCreatedAt(LocalDateTime orderCreatedAt) {
        this.orderCreatedAt = orderCreatedAt;
    }
    public LocalDateTime getOrderUpdatedAt() {
        return orderUpdatedAt;
    }
    public void setOrderUpdatedAt(LocalDateTime orderUpdatedAt) {
        this.orderUpdatedAt = orderUpdatedAt;
    }
    public OrderStatus getOrderStatus() {
        return orderStatus;
    }
    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }
}
