package com.food.fooddeliveryapp.restaurant;

import com.food.fooddeliveryapp.order.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Restaurant {
    //Show restaurant name
    //Confirm order accepted
    private String restName;
    private boolean isConform;
    private Order order;

    public String getRestName() {
        return restName;
    }

    public void setRestName(String restName) {
        this.restName = restName;
    }

    public boolean isConform() {
        return isConform;
    }

    public void setConform(boolean conform) {
        isConform = conform;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public void acceptOrder(){
        System.out.println("Restaurant accepted the order");
    }
    @Autowired
    public Restaurant(Order order){
        this.order = order;

    }

    @Override
    public String toString() {
        return "Restaurant{" +
                "restName='" + restName + '\'' +
                ", isConform=" + isConform +
                ", order=" + order +
                '}';
    }
}
