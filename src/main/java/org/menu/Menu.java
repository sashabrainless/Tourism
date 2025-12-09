package org.menu;

import org.command.*;
import org.command.admin.Edit;
import org.command.user.LookAtOrdered;
import org.command.user.OrderTrip;
import org.command.Register;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Menu {
    protected final Map<String, Command> commandMap = new HashMap<>();
    protected final Scanner scanner = new Scanner(System.in);

    public void registerCommand(String key, Command command) {
        commandMap.put(key, command);
    }

    public Menu() {
        commandRegistration();
    }

    public void commandRegistration() {
        registerCommand("1", new Register());
        registerCommand("2", new ListTrips());
        registerCommand("3", new OrderTrip());
        registerCommand("4", new LookAtOrdered());
        registerCommand("5", new Edit());
    }

    protected void showMenu() {
        System.out.println("---------- Меню ----------");

        for (Map.Entry<String, Command> entry : commandMap.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue().getDesc());
        }

        System.out.println("-1 - Допомога");
        System.out.println("0 - Вихід");
        System.out.println("--------------------------");
        System.out.print("Оберіть: ");
    }

    public void run() {
        String input;

        do {
            showMenu();
            input = scanner.nextLine().trim();

            if (commandMap.containsKey(input)) {
                commandMap.get(input).execute();
            }
            else if (input.equals("-1")) {
                help();
            }
            else if (!input.equals("0")) {
                System.out.println("Помилка! Такої команди не існує!");
            }

        } while (!input.equals("0"));

        System.out.println("Вихід з програми...");
    }

    private void help() {
        System.out.println("Список доступних команд:");
        for (Map.Entry<String, Command> entry : commandMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue().getDesc());
        }
    }
}