package org.model.trip;

import org.model.food.Food;
import org.model.transport.Transport;

import java.util.List;

public class Trip {
    String name;
    String description;
    String startDate;
    String endDate;
    public int days;
    public float totalPricePerPerson;

    private Transport transport;
    private List<Food> food;

    public Trip(String name, String description, String startDate,
                String endDate, int days, float totalPricePerPerson,
                Transport transport, List<Food> food) {

        this.name = name;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.days = days;
        this.totalPricePerPerson = totalPricePerPerson;
        this.transport = transport;
        this.food = food;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public int getDays() {
        return days;
    }

    public float getTotalPricePerPerson() {
        return totalPricePerPerson;
    }

    public String getTransport() {
        return transport.getName();
    }

    public List<Food> getFood() {
        return food;
    }

    @Override
    public String toString() {
        return "Trip{" +
                "name='" + name + '\'' +
                ", days=" + days +
                ", price=" + totalPricePerPerson +
                ", transport=" + (transport != null ? transport.getName() : "немає") +
                '}';
    }
}