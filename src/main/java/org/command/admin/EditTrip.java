package org.command.admin;

import org.command.Command;
import org.model.trip.Trip;
import org.storage.DataStore;

import java.util.Scanner;

public class EditTrip implements Command {
    @Override
    public void execute() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть назву путівки: ");
        String name = scanner.nextLine();

        for (Trip t : DataStore.ticket.trips) {
            if (t.getName().equalsIgnoreCase(name)) {
                System.out.print("Нова ціна: ");
                t.totalPricePerPerson = Float.parseFloat(scanner.nextLine());

                System.out.print("Кількість днів: ");
                t.days = Integer.parseInt(scanner.nextLine());

                System.out.println("Путівку оновлено!");
                return;
            }
        }
        System.out.println("Путівку не знайдено!");
    }

    @Override
    public String getDesc() {
        return "Редагувати путівку";
    }
}