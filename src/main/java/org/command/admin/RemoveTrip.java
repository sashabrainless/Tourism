package org.command.admin;

import org.command.Command;
import org.storage.DataStore;

import java.util.Scanner;

public class RemoveTrip implements Command {
    @Override
    public void execute() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть назву путівки: ");
        String name = sc.nextLine();
        DataStore.ticket.removeTrip(name);
    }

    @Override
    public String getDesc() {
        return "Видалити путівку";
    }
}