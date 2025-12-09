package org.model.transport;

public class Transport {
    String name;
    int capacity;
    float PricePerPerson;

    public Transport() {
    }

    public Transport(String name, int capacity, float pricePerPerson) {
        this.name = name;
        this.capacity = capacity;
        this.PricePerPerson = pricePerPerson;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setPricePerPerson(float pricePerPerson) {
        this.PricePerPerson = pricePerPerson;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public float getPricePerPerson() {
        return PricePerPerson;
    }
}
