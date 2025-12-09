package org.command.admin;

import org.command.Command;
import org.model.transport.Transport;
import org.storage.DataStore;

import java.util.Scanner;

public class EditTransport implements Command {
    @Override
    public void execute() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Назва транспорту: ");
        String name = scanner.nextLine();

        for (Transport t : DataStore.transports) {
            if (t.getName().equalsIgnoreCase(name)) {
                System.out.print("Нова місткість: ");
                t.setCapacity(Integer.parseInt(scanner.nextLine()));

                System.out.print("Нова ціна: ");
                t.setPricePerPerson(Float.parseFloat(scanner.nextLine()));

                System.out.println("Транспорт оновлено!");
                return;
            }
        }
        System.out.println("Не знайдено!");
    }

    @Override
    public String getDesc() {
        return "Редагувати транспорт";
    }
}