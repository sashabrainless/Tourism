package org.model.ticket;

import org.model.trip.Trip;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Ticket {
    public List<Trip> trips = new ArrayList<>();

    public void addTrip(Trip trip) {
        trips.add(trip);
        System.out.println("Путівку додано!");
    }

    public void removeTrip(String name) {
        trips.removeIf(t -> t.getName().equalsIgnoreCase(name));
        System.out.println("Путівку видалено!");
    }

    public void listAllTrips() {
        if (trips.isEmpty()) {
            System.out.println("Путівок немає!");
            return;
        }
        for (int i = 0; i < trips.size(); i++) {
            System.out.println("Назва: " + trips.get(i).getName());
            System.out.println("Опис: " + trips.get(i).getDescription());
            System.out.println("Початок: " + trips.get(i).getStartDate());
            System.out.println("Кінець: " + trips.get(i).getEndDate());
            System.out.println("Ціна: " + trips.get(i).getTotalPricePerPerson());
            System.out.println("Транспорт: " + trips.get(i).getTransport());
            System.out.println("Тип: " + trips.get(i).getClass().getSimpleName());
            System.out.println("--------------------------------------------");
        }
    }

    public void sortByPrice() {
        trips.sort(Comparator.comparing(Trip::getTotalPricePerPerson));
        System.out.println("Сортування за ціною виконано!");
    }

    public void sortByDays() {
        trips.sort(Comparator.comparing(Trip::getDays));
        System.out.println("Сортування за кількістю днів виконано!");
    }
}
