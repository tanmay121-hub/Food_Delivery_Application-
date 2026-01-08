package com.food.fooddeliveryapp.config;

import com.food.fooddeliveryapp.delivery.DeliveryPartner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;

@Configuration
@ComponentScan("com.food.fooddeliveryapp.restaurant")//component
@ImportResource("classpath:applicationContext.xml") //XML
public class AppConfig {
    @Bean // java object
    public DeliveryPartner deliver(){
        return new DeliveryPartner();
    }

}
