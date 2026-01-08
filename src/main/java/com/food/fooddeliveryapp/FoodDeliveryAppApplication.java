package com.food.fooddeliveryapp;

import com.food.fooddeliveryapp.config.AppConfig;
import com.food.fooddeliveryapp.delivery.DeliveryPartner;
import com.food.fooddeliveryapp.order.Order;
import com.food.fooddeliveryapp.restaurant.Restaurant;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class FoodDeliveryAppApplication {

    public static void main(String[] args) {
        //this is container
        ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);

        // for restaurant
        Restaurant restaurant = ctx.getBean(Restaurant.class);
        restaurant.setRestName("Haldiram");
        restaurant.setConform(true);
        restaurant.acceptOrder();
        System.out.println(restaurant);
        DeliveryPartner deliveryPartner =  ctx.getBean(DeliveryPartner.class);
        Order order = ctx.getBean(Order.class);
        System.out.println(order);
        deliveryPartner.setDeliParterName("Prajwal Patil");
        System.out.println(deliveryPartner);
    }

}
