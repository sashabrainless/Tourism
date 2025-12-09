package org.model.transport;

public class Bus extends Transport {
    String number;
    int seat;

    public Bus(String name, int capacity, float pricePerPerson) {
        super(name, capacity, pricePerPerson);
    }

    public Bus(String name, int capacity, float pricePerPerson, String number, int seat) {
        super(name, capacity, pricePerPerson);
        this.number = number;
        this.seat = seat;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public void setSeat(int seat) {
        this.seat = seat;
    }

    public String getNumber() {
        return number;
    }

    public int getSeat() {
        return seat;
    }
}
