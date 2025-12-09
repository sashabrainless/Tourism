package org.model.trip;

import org.model.food.Food;
import org.model.transport.Transport;

import java.util.List;

public class Vacation extends Trip {
    String destination, hotel;
    float minMoney;

    public Vacation(String name, String description, String startDate, String endDate, int days, float totalPricePerPerson, Transport transport, List<Food> food, String destination, String hotel, float minMoney) {
        super(name, description, startDate, endDate, days, totalPricePerPerson, transport, food);
        this.destination = destination;
        this.hotel = hotel;
        this.minMoney = minMoney;
    }

    public String getDestination() {
        return destination;
    }

    public String getHotel() {
        return hotel;
    }

    public float getMinMoney() {
        return minMoney;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setHotel(String hotel) {
        this.hotel = hotel;
    }

    public void setMinMoney(float minMoney) {
        this.minMoney = minMoney;
    }
}
