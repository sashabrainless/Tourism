package org.model.transport;

public class Airplane extends Transport {
    String seat;

    public Airplane(String name, int capacity, float pricePerPerson) {
        super(name, capacity, pricePerPerson);
    }

    public Airplane(String name, int capacity, float pricePerPerson, String seat) {
        super(name, capacity, pricePerPerson);
        this.seat = seat;
    }

    public void setSeat(String seat) {
        this.seat = seat;
    }

    public String getSeat() {
        return seat;
    }
}
