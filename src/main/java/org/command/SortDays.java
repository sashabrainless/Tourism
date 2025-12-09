package org.command;

import org.model.ticket.Ticket;
import org.storage.DataStore;

public class SortDays implements Command {

    @Override
    public String getDesc() { return "Сортувати за кількістю днів"; }

    @Override
    public void execute() {
        DataStore.ticket.sortByDays();
    }
}