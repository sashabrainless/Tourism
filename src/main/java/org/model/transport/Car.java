package org.model.transport;

public class Car extends Transport {
    String number, model;

    public Car(String name, int capacity, float pricePerPerson) {
        super(name, capacity, pricePerPerson);
    }

    public Car(String name, int capacity, float pricePerPerson, String number,  String model) {
        super(name, capacity, pricePerPerson);
        this.number = number;
        this.model = model;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public String getNumber() {
        return number;
    }
}
