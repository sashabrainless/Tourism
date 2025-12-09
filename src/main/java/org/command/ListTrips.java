package org.command;

import org.storage.DataStore;

public class ListTrips implements Command {

    @Override
    public void execute() {
        DataStore.ticket.listAllTrips();
    }

    @Override
    public String getDesc() {
        return "Переглянути доступні путівки";
    }
}