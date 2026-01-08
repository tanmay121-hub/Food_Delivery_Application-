package com.food.fooddeliveryapp.order;

public class Order {
    private String id;
    private String orderName;

    public Order() {
    }

    public Order(String id, String orderName) {
        this.id = id;
        this.orderName = orderName;
    }

    public void orderDetails(){
        System.out.println("Your Order is placed:");
        System.out.println("id :"+id);
    }

    @Override
    public String toString() {
        return "Order{" +
                "id='" + id + '\'' +
                ", orderName='" + orderName + '\'' +
                '}';
    }
}
