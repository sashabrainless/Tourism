package org.command.admin;

import org.command.Command;
import org.model.transport.*;
import org.storage.DataStore;

import java.util.Scanner;

public class AddTransport implements Command {

    @Override
    public void execute() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1 - Машина");
        System.out.println("2 - Потяг");
        System.out.println("3 - Автобус");
        System.out.println("4 - Літак");
        System.out.println("5 - Корабель");
        System.out.print("Оберіть тип транспорту: ");

        String type = scanner.nextLine();
        Transport transport;

        System.out.print("Назва: ");
        String name = scanner.nextLine();
        System.out.print("Місткість: ");
        int capacity = Integer.parseInt(scanner.nextLine());
        System.out.print("Ціна за людину: ");
        float price = Float.parseFloat(scanner.nextLine());

        switch (type) {
            case "1":
                System.out.print("Номер: ");
                String carNumber = scanner.nextLine();
                System.out.print("Модель: ");
                String model = scanner.nextLine();
                transport = new Car(name, capacity, price, carNumber, model);
                break;
            case "2":
                System.out.print("Звідки: ");
                String departureStation = scanner.nextLine();
                System.out.print("Куди: ");
                String destinationStation = scanner.nextLine();
                System.out.print("Вагон: ");
                int carridge = scanner.nextInt();
                System.out.print("Місце: ");
                int trainSeat = scanner.nextInt();
                transport = new Train(name, capacity, price, departureStation, destinationStation, carridge, trainSeat);
                break;
            case "3":
                System.out.print("Номер: ");
                String busNumber = scanner.nextLine();
                System.out.print("Місце: ");
                int busSeat = scanner.nextInt();
                transport = new Bus(name, capacity, price, busNumber, busSeat);
                break;
            case "4":
                System.out.print("Місце: ");
                String airplaneSeat = scanner.nextLine();
                transport = new Airplane(name, capacity, price, airplaneSeat);
                break;
            case "5":
                System.out.print("Звідки: ");
                String departurePort = scanner.nextLine();
                System.out.print("Куди: ");
                String destinationPort = scanner.nextLine();
                System.out.print("Місце: ");
                int shipSeat = scanner.nextInt();
                transport = new Ship(name, capacity, price, departurePort, destinationPort, shipSeat);
                break;
            default:
                System.out.println("Помилка вибору!");
                return;
        }

        DataStore.transports.add(transport);
        System.out.println("Транспорт додано!");
    }

    @Override
    public String getDesc() {
        return "Додати транспорт";
    }
}