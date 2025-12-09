package org.command;

import org.storage.DataStore;

public class SortPrice implements Command {

    @Override
    public void execute() {
        DataStore.ticket.sortByPrice();
    }

    @Override
    public String getDesc() {
        return "Сортувати за ціною";
    }
}