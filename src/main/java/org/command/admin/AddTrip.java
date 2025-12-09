package org.command.admin;

import org.command.Command;
import org.model.food.Food;
import org.model.transport.Ship;
import org.model.transport.Transport;
import org.model.trip.Cruise;
import org.model.trip.Treatment;
import org.model.trip.Trip;
import org.model.trip.Vacation;
import org.storage.DataStore;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AddTrip implements Command {

    @Override
    public void execute() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1 - Відпочинок");
        System.out.println("2 - Круїз");
        System.out.println("3 - Лікування");
        System.out.print("Оберіть тип путівки: ");

        String type = scanner.nextLine();

        System.out.print("Назва: ");
        String name = scanner.nextLine();
        System.out.print("Опис: ");
        String desc = scanner.nextLine();
        System.out.print("Дата початку: ");
        String start = scanner.nextLine();
        System.out.print("Дата кінця: ");
        String end = scanner.nextLine();
        System.out.print("Кількість днів: ");
        int days = scanner.nextInt();
        System.out.print("Базова ціна: ");
        float price = scanner.nextFloat();

        Transport chosenTransport = null;
        List<Transport> available = new ArrayList<>();

        for (Transport t : DataStore.transports) {
            if (type.equals("2") && !(t instanceof Ship))
                continue;
            available.add(t);
        }

        if (available.isEmpty()) {
            System.out.println("Немає доступного транспорту!");
            return;
        }

        System.out.println("Оберіть транспорт:");
        for (int i = 0; i < available.size(); i++) {
            System.out.println((i + 1) + " - " + available.get(i).getName() +
                    " (" + available.get(i).getClass().getSimpleName() + ")");
        }

        scanner.nextLine();
        int tIndex = Integer.parseInt(scanner.nextLine()) - 1;
        chosenTransport = available.get(tIndex);

        List<Food> chosenFood = new ArrayList<>();
        if (!DataStore.foods.isEmpty()) {
            System.out.println("Оберіть їжу (через кому: 1,2):");
            for (int i = 0; i < DataStore.foods.size(); i++) {
                System.out.println((i + 1) + " - " + DataStore.foods.get(i).getName());
            }
            String[] foodIndexes = scanner.nextLine().split(",");
            for (String s : foodIndexes) {
                int idx = Integer.parseInt(s.trim()) - 1;
                chosenFood.add(DataStore.foods.get(idx));
            }
        }

        Trip trip;
        switch (type) {
            case "1":
                System.out.print("Куди: ");
                String destination = scanner.nextLine();
                System.out.print("Готель: ");
                String hotel = scanner.nextLine();
                System.out.print("Мінімальна кількість грошей: ");
                float minMoney = scanner.nextFloat();
                Vacation vacation = new Vacation(name, desc, start, end, days, price, chosenTransport, chosenFood, destination, hotel, minMoney);
                trip = vacation;
                break;

            case "2":
                trip = new Cruise(name, desc, start, end, days, price, chosenTransport, chosenFood);
                break;

            case "3":
                System.out.print("Діагноз: ");
                String diagnosis = scanner.nextLine();
                System.out.print("Лікарня: ");
                String hospital = scanner.nextLine();
                Treatment tr = new Treatment(name, desc, start, end, days, price, chosenTransport, chosenFood, diagnosis, hospital);
                trip = tr;
                break;

            default:
                System.out.println("Помилка!");
                return;
        }

        DataStore.ticket.addTrip(trip);
    }

    @Override
    public String getDesc() {
        return "Додати путівку";
    }
}