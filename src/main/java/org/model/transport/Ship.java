package org.model.transport;

public class Ship extends Transport {
    String departurePort, destinationPort;
    int seat;

    public Ship(String name, int capacity, float pricePerPerson) {
        super(name, capacity, pricePerPerson);
    }

    public Ship(String name, int capacity, float pricePerPerson, String departurePort, String destinationPort, int seat) {
        super(name, capacity, pricePerPerson);
        this.departurePort = departurePort;
        this.destinationPort = destinationPort;
        this.seat = seat;
    }
}
