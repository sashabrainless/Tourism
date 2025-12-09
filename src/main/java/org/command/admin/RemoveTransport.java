package org.command.admin;

import org.command.Command;
import org.storage.DataStore;

import java.util.Scanner;

public class RemoveTransport implements Command {
    @Override
    public void execute() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Назва транспорту: ");
        String name = sc.nextLine();

        DataStore.transports.removeIf(t -> t.getName().equalsIgnoreCase(name));
        System.out.println("Транспорт видалено!");
    }

    @Override
    public String getDesc() {
        return "Видалити транспорт";
    }
}