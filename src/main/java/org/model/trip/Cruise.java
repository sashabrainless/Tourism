package org.model.trip;

import org.model.food.Food;
import org.model.transport.Transport;

import java.util.List;

public class Cruise extends Trip {

    public Cruise(String name, String description, String startDate, String endDate, int days, float totalPricePerPerson, Transport transport, List<Food> food) {
        super(name, description, startDate, endDate, days, totalPricePerPerson, transport, food);
    }
}
