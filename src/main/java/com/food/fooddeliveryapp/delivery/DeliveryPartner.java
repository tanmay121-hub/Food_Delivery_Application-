package com.food.fooddeliveryapp.delivery;

public class DeliveryPartner {
    private String deliParterName;

    public void deliver(){
        System.out.println("Order delivered");
        System.out.println("Order delivered by "+deliParterName);
    }

    public String getDeliParterName() {
        return deliParterName;
    }

    public void setDeliParterName(String deliParterName) {
        this.deliParterName = deliParterName;
    }

    @Override
    public String toString() {
        return "DeliveryPartner{" +
                "deliParterName='" + deliParterName + '\'' +
                '}';
    }
}
