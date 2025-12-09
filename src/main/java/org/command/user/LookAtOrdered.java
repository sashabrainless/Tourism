package org.command.user;

import org.command.Command;
import org.storage.DataStore;

public class LookAtOrdered implements Command {

    @Override
    public void execute() {
        if (DataStore.orderedTrips.isEmpty()) {
            System.out.println("Замовлень немає!");
            return;
        }

        System.out.println("Ваші замовлення:");
        DataStore.orderedTrips.forEach(System.out::println);
    }

    @Override
    public String getDesc() {
        return "Переглянути замовлені путівки";
    }
}