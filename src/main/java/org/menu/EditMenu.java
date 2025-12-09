package org.menu;

import org.command.*;
import org.command.admin.*;

public class EditMenu extends Menu implements Command {

    public void commandRegistration() {
        registerCommand("1", new AddTrip());
        registerCommand("2", new EditTrip());
        registerCommand("3", new RemoveTrip());
        registerCommand("4", new AddTransport());
        registerCommand("5", new EditTransport());
        registerCommand("6", new RemoveTransport());
        registerCommand("7", new AddFood());
        registerCommand("8", new EditFood());
        registerCommand("9", new RemoveFood());
        registerCommand("10", new ListTrips());
    }

    @Override
    public void execute() {
        run();
    }
}
