package org.command.user;

import org.command.Command;
import org.model.trip.Trip;
import org.storage.DataStore;

import java.util.Scanner;

public class OrderTrip implements Command {

    @Override
    public void execute() {
        if (DataStore.currentUser == null) {
            System.out.println("Спочатку зареєструйтесь!");
            return;
        }

        Scanner sc = new Scanner(System.in);
        DataStore.ticket.listAllTrips();

        System.out.print("Введіть назву путівки: ");
        String name = sc.nextLine();

        for (Trip t : DataStore.ticket.trips) {
            if (t.getName().equalsIgnoreCase(name)) {
                DataStore.orderedTrips.add(t.getName());
                System.out.println("Путівку замовлено!");
                return;
            }
        }

        System.out.println("Путівку не знайдено!");
    }

    @Override
    public String getDesc() {
        return "Замовити путівку";
    }
}