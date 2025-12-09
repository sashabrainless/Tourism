package org.model.transport;

public class Train extends Transport {
    String departureStation, destinationStation;
    int carridge, seat;

    public Train(String name, int capacity, float pricePerPerson) {
        super(name, capacity, pricePerPerson);
    }

    public Train(String name, int capacity, float pricePerPerson, String departureStation, String destinationStation, int carridge, int seat) {
        super(name, capacity, pricePerPerson);
        this.departureStation = departureStation;
        this.destinationStation = destinationStation;
        this.carridge = carridge;
        this.seat = seat;
    }

    public void setDepartureStation(String departureStation) {
        this.departureStation = departureStation;
    }

    public void setDestinationStation(String destinationStation) {
        this.destinationStation = destinationStation;
    }

    public void setCarridge(int carridge) {
        this.carridge = carridge;
    }

    public void setSeat(int seat) {
        this.seat = seat;
    }

    public String getDepartureStation() {
        return departureStation;
    }

    public String getDestinationStation() {
        return destinationStation;
    }

    public int getCarridge() {
        return carridge;
    }

    public int getSeat() {
        return seat;
    }
}
